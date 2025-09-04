package com.aktie.feira.infra.smtp.repositories;

import com.aktie.feira.domain.strategy.IEmailStrategy;
import com.aktie.feira.domain.utils.Utils;
import io.quarkus.mailer.Mail;
import io.quarkus.mailer.Mailer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Map;

@ApplicationScoped
public class PasswordResetedStrategy implements IEmailStrategy {

    @Inject
    Mailer mailer;

    @ConfigProperty(name = "feira.base-url")
    String baseUrl;

    @ConfigProperty(name = "feira.base-image")
    String baseImage;

    @Override
    public void sendEmail(Map<String, Object> data) {
        String to = (String) data.get("email");

        String link = baseUrl + "/auth";
        String htmlContent = Utils.loadHtmlTemplate("templates/pub/password-reseted.html")
                .replace("${resetLink}", link)
                .replace("${baseImage}", baseImage);

        String subject = "Senha redefinida com sucesso - Feira Fácil";

        mailer.send(Mail.withHtml(to, subject, htmlContent));
    }
}
