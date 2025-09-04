package com.aktie.feira.infra.smtp;

import com.aktie.feira.domain.strategy.IEmailStrategy;
import com.aktie.feira.infra.smtp.enums.EnumEmailType;
import com.aktie.feira.infra.smtp.repositories.ConfirmEmailStrategy;
import com.aktie.feira.infra.smtp.repositories.ForgotPasswordStrategy;
import com.aktie.feira.infra.smtp.repositories.PasswordResetedStrategy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class EmailStrategyProvider {

    private final Map<EnumEmailType, IEmailStrategy> strategyMap = new HashMap<>();

    @Inject
    public EmailStrategyProvider(
            ConfirmEmailStrategy confirmEmailStrategy,
            ForgotPasswordStrategy forgotPasswordStrategy,
            PasswordResetedStrategy passwordResetedStrategy
    ) {
        strategyMap.put(EnumEmailType.CONFIRM_EMAIL, confirmEmailStrategy);
        strategyMap.put(EnumEmailType.RESET_PASSWORD, forgotPasswordStrategy);
        strategyMap.put(EnumEmailType.FORGOT_PASSWORD, passwordResetedStrategy);
    }

    public IEmailStrategy getStrategy(EnumEmailType type) {
        return strategyMap.get(type);
    }
}
