package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumAcquirerStatus implements IEnum {

    REGISTRATION("REGISTRATION"),
    AFFILIATION("AFFILIATION"),
    ACTIVE("ACTIVE"),
    REFUSED("REFUSED"),
    SUSPENDED("SUSPENDED"),
    BLOCKED("BLOCKED"),
    INACTIVE("INACTIVE");

    private final String key;

    private EnumAcquirerStatus(String key) {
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

    public static EnumAcquirerStatus parseByKey(String key) {
        return (EnumAcquirerStatus) EnumUtil.parseByKey(EnumAcquirerStatus.class, key);
    }
    
}