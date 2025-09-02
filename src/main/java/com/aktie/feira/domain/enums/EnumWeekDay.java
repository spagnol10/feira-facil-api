package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author Wellynton Spagnol
 */
public enum EnumWeekDay implements IEnum {

    MONDAY("MONDAY", "Segunda-feira"),
    TUESDAY("TUESDAY", "Terça-feira"),
    WEDNESDAY("WEDNESDAY", "Quarta-feira"),
    THURSDAY("THURSDAY", "Quinta-feira"),
    FRIDAY("FRIDAY", "Sexta-feira"),
    SATURDAY("SATURDAY", "Sábado"),
    SUNDAY("SUNDAY", "Domingo");

    private final String key;

    private final String description;

    private EnumWeekDay(String key, String description) {
        this.key = key;
        this.description = description;
    }

    @Override
    public String getKey() {
        return key;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean containsInEnum(String key) {
        return parseByKey(key) != null;
    }

    public static EnumWeekDay parseByKey(String key) {
        return (EnumWeekDay) EnumUtil.parseByKey(EnumWeekDay.class, key);
    }

}
