package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMeasurementType implements IEnum {

    UNIDADE("UNIDADE", "Unidade"),
    CAIXA("CAIXA", "Caixa"),
    PESO("PESO", "Peso"),
    VOLUME("VOLUME", "Volume");

    private final String key;
    private final String label;

    EnumMeasurementType(String key, String label) {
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

    public static EnumMeasurementType parseByKey(String key) {
        return EnumUtil.parseByKey(EnumMeasurementType.class, key);
    }
}