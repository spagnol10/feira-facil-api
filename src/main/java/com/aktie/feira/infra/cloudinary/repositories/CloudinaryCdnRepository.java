package com.aktie.feira.infra.cloudinary.repositories;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.external.ICdnClient;
import com.aktie.feira.infra.cloudinary.client.RestClientCloudinary;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.infra.utils.exception.WebApplicationExceptionConverter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import jakarta.xml.bind.DatatypeConverter;

/**
 * @author SRamos
 * 
 * Para mais detalhes sobre a API do Cloudinary, consulte:
 * https://cloudinary.com/documentation/image_upload_api_reference
 */
@ApplicationScoped
public class CloudinaryCdnRepository implements ICdnClient {

    @Inject
    @RestClient
    RestClientCloudinary restClient;

    @Inject
    Logger logger;

    @ConfigProperty(name = "cloudinary.cloud-name")
    private String cloudName;

    @ConfigProperty(name = "cloudinary.api-key")
    private String apiKey;

    @ConfigProperty(name = "cloudinary.api-secret")
    private String apiSecret;

    @ConfigProperty(name = "cloudinary.folder")
    private String folder;

    @Override
    public String uploadImage(String base64, String fileName) {

        try {
            String publicId = (fileName != null && !fileName.trim().isEmpty())
                    ? sanitizeFileName(fileName)
                    : "image_" + UUID.randomUUID().toString();

            var timestamp = System.currentTimeMillis() / 1000;
            Map<String, Object> params = Map.of(
                    "folder", folder,
                    "public_id", publicId,
                    "timestamp", timestamp);
            String formattedBase64 = formatBase64(base64);
            String signature = gerarAssinatura(params, apiSecret);

            var response = restClient.uploadImage(cloudName, formattedBase64, signature,
                    apiKey, timestamp, publicId, folder);

            logger.info("Imagem enviada com sucesso para o Cloudinary. Public ID: " + response.getPublicId());

            return response.getSecureUrl();
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

    private String formatBase64(String base64) {
        if (base64.startsWith("data:")) {
            return base64;
        }

        return "data:image/jpeg;base64," + base64;
    }

    private String sanitizeFileName(String fileName) {
        if (fileName.contains(".")) {
            fileName = fileName.substring(0, fileName.lastIndexOf("."));
        }

        return fileName.replaceAll("[^a-zA-Z0-9_-]", "_");
    }

    public static String gerarAssinatura(Map<String, Object> params, String apiSecret) throws Exception {
        // Necessário ordenar
        Map<String, Object> paramsOrdenados = new TreeMap<>(params);

        StringBuilder stringParams = new StringBuilder();
        for (Map.Entry<String, Object> entry : paramsOrdenados.entrySet()) {
            if (stringParams.length() > 0) {
                stringParams.append("&");
            }
            stringParams.append(entry.getKey()).append("=").append(entry.getValue());
        }

        String stringParaAssinar = stringParams.toString() + apiSecret;

        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] digest = md.digest(stringParaAssinar.getBytes(StandardCharsets.UTF_8));

        return DatatypeConverter.printHexBinary(digest).toLowerCase();
    }

    private AktieException handleException(Exception ex) {
        if (ex instanceof WebApplicationException) {
            var response = WebApplicationExceptionConverter.convertExceptionToObject((WebApplicationException) ex, String.class);

            logger.error("Cloudinary Error: " + response);
        }

        return new AktieException(EnumErrorCode.ERRO_COMUNICACAO, "Cloudinary");
    }

    @Override
    public void deleteImage(String fileName) {
        try {
            String publicId = extractPublicIdFromUrl(fileName);

            var timestamp = System.currentTimeMillis() / 1000;
            Map<String, Object> params = Map.of("public_id", publicId, "timestamp", timestamp);

            String signature = gerarAssinatura(params, apiSecret);

            var response = restClient.deleteImage(cloudName, publicId, signature, apiKey, timestamp);

            if (!response.getResult().equals("ok")) {
                logger.warn("Falha ao deletar imagem no Cloudinary. Public ID: " + publicId + ", Result: " + response.getResult());
                
                throw new AktieException(EnumErrorCode.ERRO_COMUNICACAO, "Falha ao deletar imagem no Cloudinary");
            }

            logger.info("Imagem deletada com sucesso no Cloudinary. Public ID: " + publicId);

        } catch (Exception ex) {
            logger.error("Erro ao deletar imagem no Cloudinary: " + ex.getMessage(), ex);
            throw handleException(ex);
        }
    }

    /**
     * Extrai o public_id de uma URL do Cloudinary ou retorna o fileName se não for uma URL
     * URL padrão: https://res.cloudinary.com/cloud_name/image/upload/v123456/folder/filename.ext
     * 
     * @param fileNameOrUrl O nome do arquivo ou URL completa da imagem
     * @return O public_id extraído
     */
    private String extractPublicIdFromUrl(String fileNameOrUrl) {
        if (fileNameOrUrl == null || fileNameOrUrl.trim().isEmpty()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Nome do arquivo ou URL");
        }

        if (fileNameOrUrl.contains("cloudinary.com")) {
            try {
                String[] parts = fileNameOrUrl.split("/");

                boolean foundUpload = false;
                StringBuilder publicIdBuilder = new StringBuilder();

                for (String part : parts) {

                    if (foundUpload && !part.startsWith("v")) {
                        if (publicIdBuilder.length() > 0) {
                            publicIdBuilder.append("/");
                        }
                        // Remove extensão do último segmento
                        if (part.contains(".")) {
                            part = part.substring(0, part.lastIndexOf("."));
                        }

                        publicIdBuilder.append(part);

                    } else if ("upload".equals(part)) {
                        foundUpload = true;
                    }
                }

                String extractedId = publicIdBuilder.toString();

                if (!extractedId.isEmpty()) {
                    return extractedId;
                }
            } catch (Exception e) {
                logger.warn("Falha ao extrair public_id da URL, usando como fileName: " + fileNameOrUrl);
            }
        }

        String sanitizedName = sanitizeFileName(fileNameOrUrl);

        return folder + "/" + sanitizedName;
    }
}
