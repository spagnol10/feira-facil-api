package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMeasurementUnit implements IEnum {
    
    KG("Kilograma"),
    G("Grama"),
    L("Litro"),
    ML("Mililitro"),
    QTD("Quantidade");

    private final String key;

    private EnumMeasurementUnit(String key) {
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

    public static EnumMeasurementUnit parseByKey(String key) {
        return (EnumMeasurementUnit) EnumUtil.parseByKey(EnumMeasurementUnit.class, key);
    }

}