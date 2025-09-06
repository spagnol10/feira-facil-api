package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author Wellynton Spagnol
 */
public enum EnumPlanType implements IEnum {

    TRIAL("TRIAL"),
    WITH_POS_SUBSCRIPTION("WITH_POS_SUBSCRIPTION"),
    WITH_PIX_SUBSCRIPTION("WITH_PIX_SUBSCRIPTION");

    private final String key;

    private EnumPlanType(String key) {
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

    public static EnumPlanType parseByKey(String key) {
        return (EnumPlanType) EnumUtil.parseByKey(EnumPlanType.class, key);
    }

}