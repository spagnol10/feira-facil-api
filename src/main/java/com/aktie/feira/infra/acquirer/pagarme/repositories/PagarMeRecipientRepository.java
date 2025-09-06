package com.aktie.feira.infra.acquirer.pagarme.repositories;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.enums.EnumAcquirerStatus;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.external.IAcquirerRecipientClient;
import com.aktie.feira.infra.acquirer.pagarme.client.RestClientPagarme;
import com.aktie.feira.infra.acquirer.pagarme.mapper.PagarmeCreateRecipientMapper;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.infra.utils.exception.WebApplicationExceptionConverter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

@ApplicationScoped
public class PagarMeRecipientRepository implements IAcquirerRecipientClient {

    @Inject
    @RestClient
    RestClientPagarme restClient;

    @ConfigProperty(name = "pagarme.token")
    private String token;

    @ConfigProperty(name = "pagarme.service.name")
    private String serviceName;

    @Override
    public AcquirerConfigDTO create(AcquirerConfigDTO dto) {
        try {
            var pgmeDTO = PagarmeCreateRecipientMapper.toPagarme(dto);
            
            var response = restClient.createRecipient(token, serviceName, pgmeDTO);

            dto.setAcquirerId(response.getId());
            dto.setStatus(EnumAcquirerStatus.parseByKey(response.getStatus()));

            return dto;
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

    public AktieException handleException(Exception ex) {
        if (ex instanceof WebApplicationException webApplicationException) {
            var response = WebApplicationExceptionConverter.convertExceptionToObject(webApplicationException,
                    String.class);

            System.out.println(response);
        }

        return new AktieException(EnumErrorCode.ERRO_COMUNICACAO, "Stone");
    }

}
