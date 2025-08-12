package com.aktie.feira.domain.strategy;

import java.util.Map;

public interface IEmailStrategy {
    void sendEmail(Map<String, Object> data);
}
