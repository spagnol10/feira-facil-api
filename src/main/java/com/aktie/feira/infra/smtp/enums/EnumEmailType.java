package com.aktie.feira.infra.smtp.enums;

import com.aktie.feira.domain.enums.IEnum;

import java.util.Arrays;

public enum EnumEmailType implements IEnum {
    CONFIRM_EMAIL("confirmEmail"),
    RESET_PASSWORD("resetPassword"),
    FORGOT_PASSWORD("forgotPassword"),;

    private final String type;

    EnumEmailType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public String getKey() {
        return this.name();
    }

    @Override
    public boolean containsInEnum(String key) {
        if (key == null) return false;
        return Arrays.stream(EnumEmailType.values())
                .anyMatch(e -> e.name().equalsIgnoreCase(key) || e.type.equalsIgnoreCase(key));
    }
}