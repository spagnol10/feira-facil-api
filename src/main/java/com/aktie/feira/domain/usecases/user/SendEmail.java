package com.aktie.feira.domain.usecases.user;

import java.util.Map;

import com.aktie.feira.domain.strategy.IEmailStrategy;

public class SendEmail {

    private final IEmailStrategy emailSender;

    public SendEmail(IEmailStrategy emailSender) {
        this.emailSender = emailSender;
    }

    public void execute(Map<String, Object> emailData) {
        emailSender.sendEmail(emailData);
    }
}