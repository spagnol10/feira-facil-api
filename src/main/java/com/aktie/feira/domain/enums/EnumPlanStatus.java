package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author Wellynton Spagnol
 */
public enum EnumPlanStatus implements IEnum {

    ACTIVE("ACTIVE"),
    EXPIRED("EXPIRED"),
    CHANGED("CHANGED"),
    CANCELLED("CANCELLED");

    private final String key;

    private EnumPlanStatus(String key) {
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

    public static EnumPlanStatus parseByKey(String key) {
        return (EnumPlanStatus) EnumUtil.parseByKey(EnumPlanStatus.class, key);
    }

}