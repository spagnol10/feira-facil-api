package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumGender implements IEnum {

    MALE("MALE"),
    FEMALE("FEMALE");

    private final String key;

    private EnumGender(String key) {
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

    public static EnumGender parseByKey(String key) {
        return (EnumGender) EnumUtil.parseByKey(EnumGender.class, key);
    }

}
