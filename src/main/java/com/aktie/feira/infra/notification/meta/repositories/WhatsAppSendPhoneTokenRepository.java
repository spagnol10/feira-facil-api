package com.aktie.feira.infra.notification.meta.repositories;

import java.util.List;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.ISendPhoneTokenRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.infra.notification.meta.client.RestClientMeta;
import com.aktie.feira.infra.notification.meta.dto.ComponentDTO;
import com.aktie.feira.infra.notification.meta.dto.LanguageDTO;
import com.aktie.feira.infra.notification.meta.dto.ParameterDTO;
import com.aktie.feira.infra.notification.meta.dto.TemplateDTO;
import com.aktie.feira.infra.notification.meta.dto.WhatsAppMessageDTO;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.infra.utils.exception.WebApplicationExceptionConverter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

@ApplicationScoped
public class WhatsAppSendPhoneTokenRepository implements ISendPhoneTokenRepository {

    @Inject
    @RestClient
    private RestClientMeta restClient;

    @ConfigProperty(name = "whatsapp.meta-code")
    private String metaCode;

    @ConfigProperty(name = "whatsapp.meta-token")
    private String metaToken;

    private final String MESSAGING_PRODUCT = "whatsapp";
    private final String MESSAGING_TYPE = "template";
    private final String TEMPLATE_NAME = "authtoken";
    private final String LANGUAGE_CODE = "pt_BR";
    private final String MSG_TYPE_BODY = "body";
    private final String MSG_TYPE_TEXT = "text";
    private final String MSG_TYPE_BUTTON = "button";

    @Override
    public String send(String phoneNumber, String token) {
        var formattedPhone = phoneNumber.replaceAll("[^0-9]", "");
        var phone = formattedPhone.startsWith("55") ? formattedPhone : "55" + formattedPhone;

        var message = new WhatsAppMessageDTO();
        var language = new LanguageDTO();
        var template = new TemplateDTO();
        var componentToken = new ComponentDTO();
        var componentButton = new ComponentDTO();

        var parameterToken = new ParameterDTO();
        parameterToken.setType(MSG_TYPE_TEXT);
        parameterToken.setText(token);

        componentToken.setType(MSG_TYPE_BODY);
        componentToken.setParameters(List.of(parameterToken));

        var parameterButton = new ParameterDTO();
        parameterButton.setType(MSG_TYPE_TEXT);
        parameterButton.setText(token);

        componentButton.setIndex("0");
        componentButton.setSubType("url");
        componentButton.setType(MSG_TYPE_BUTTON);
        componentButton.setParameters(List.of(parameterButton));

        message.setMessagingProduct(MESSAGING_PRODUCT);
        message.setTo(phone);
        message.setType(MESSAGING_TYPE);

        language.setCode(LANGUAGE_CODE);

        template.setName(TEMPLATE_NAME);
        template.setLanguage(language);
        template.setComponents(List.of(componentToken, componentButton));

        message.setTemplate(template);

        try {
            var response = restClient.send(metaToken, metaCode, message);
    
            return ListUtil.first(response.getMessages()).getId();
        } catch (Exception ex) {
            throw handleException(ex);
        }

    }

    public AktieException handleException(Exception ex) {
        if (ex instanceof WebApplicationException) {
            var response = WebApplicationExceptionConverter.convertExceptionToObject((WebApplicationException) ex,
                    String.class);

            System.out.println(response);
        }

        return new AktieException(EnumErrorCode.ERRO_COMUNICACAO, "Meta API");
    }

}
