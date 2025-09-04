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
public class ForgotPasswordStrategy implements IEmailStrategy {

    @Inject
    Mailer mailer;

    @ConfigProperty(name = "feira.base-url")
    String baseUrl;

    @ConfigProperty(name = "feira.base-image")
    String baseImage;

    @Override
    public void sendEmail(Map<String, Object> data) {
        String to = (String) data.get("email");
        String token = (String) data.get("token");

        String link = baseUrl + "/auth?token=" + token;
        String htmlContent = Utils.loadHtmlTemplate("templates/pub/reset-password.html")
                .replace("${resetLink}", link)
                .replace("${baseImage}", baseImage);

        String subject = "Redefina sua senha - Feira Fácil";

        mailer.send(Mail.withHtml(to, subject, htmlContent));
    }
}

