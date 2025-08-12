package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMeasurementType implements IEnum {
    
    UNIT("UNIT"),
    BOX("BOX"),
    WEIGHT("WEIGHT"),
    VOLUME("VOLUME");

    private final String key;

    private EnumMeasurementType(String key) {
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

    public static EnumMeasurementType parseByKey(String key) {
        return (EnumMeasurementType) EnumUtil.parseByKey(EnumMeasurementType.class, key);
    }

}