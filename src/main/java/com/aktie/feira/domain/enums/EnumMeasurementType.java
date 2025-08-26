package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMeasurementType implements IEnum {

    UNIDADE("UNIT", "Unidade"),
    CAIXA("BOX", "Caixa"),
    PESO("WEIGHT", "Peso"),
    VOLUME("VOLUME", "Volume");

    private final String key;
    private final String label;

    private EnumMeasurementType(String key, String label) {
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
        return (EnumMeasurementType) EnumUtil.parseByKey(EnumMeasurementType.class, key);
    }
}