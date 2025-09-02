package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

import java.time.LocalDateTime;

/**
 * @author Wellynton Spagnol
 */
public enum EnumExpirationTime implements IEnum {

    NEVER("NEVER"),
    FIVE_MINUTES("FIVE_MINUTES"),
    ONE_DAY("ONE_DAY"),
    ONE_WEEK("ONE_WEEK"),
    ONE_MONTH("ONE_MONTH"),
    SIX_MONTHS("SIX_MONTHS");

    private final String key;

    EnumExpirationTime(String key) {
        this.key = key;
    }

    @Override
    public String getKey() {
        return key;
    }

    @Override
    public boolean containsInEnum(String key) {
        return parseByKey(key) != null;
    }

    public static EnumExpirationTime parseByKey(String key) {
        return EnumUtil.parseByKey(EnumExpirationTime.class, key);
    }

    public static LocalDateTime calculateExpirationDate(EnumExpirationTime expirationTime) {
        final LocalDateTime now = LocalDateTime.now();
        return switch (expirationTime) {
            case NEVER -> null;
            case FIVE_MINUTES -> now.plusMinutes(5);
            case ONE_DAY -> now.plusDays(1);
            case ONE_WEEK -> now.plusWeeks(1);
            case ONE_MONTH -> now.plusMonths(1);
            case SIX_MONTHS -> now.plusMonths(6);
        };
    }


}