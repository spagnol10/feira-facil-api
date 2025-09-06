package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMeasurementUnit implements IEnum {

    KILOGRAMA("KILOGRAMA", "Kilograma"),
    GRAMA("GRAMA", "Grama"),
    LITRO("LITRO", "Litro"),
    MILILITRO("MILILITRO", "Mililitro"),
    QUANTIDADE("QUANTIDADE", "Quantidade");

    private final String key;
    private final String label;

    EnumMeasurementUnit(String key, String label) {
        this.key = key;
        this.label = label;
    }

    @Override
    public String getKey() {
        return key;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public boolean containsInEnum(String key) {
        return parseByKey(key) != null;
    }

    public static EnumMeasurementUnit parseByKey(String key) {
        return EnumUtil.parseByKey(EnumMeasurementUnit.class, key);
    }
}