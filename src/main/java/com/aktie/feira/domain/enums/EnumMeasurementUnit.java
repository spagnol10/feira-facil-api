package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMeasurementUnit implements IEnum {

    KILOGRAMA("KG", "Kilograma"),
    GRAMA("G", "Grama"),
    LITRO("L", "Litro"),
    MILILITRO("ML", "Mililitro"),
    QUANTIDADE("QTD", "Quantidade");

    private final String key;
    private final String label;

    private EnumMeasurementUnit(String key, String label) {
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
        return (EnumMeasurementUnit) EnumUtil.parseByKey(EnumMeasurementUnit.class, key);
    }
}