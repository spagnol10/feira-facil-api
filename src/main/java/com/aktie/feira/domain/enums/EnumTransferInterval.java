package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumTransferInterval implements IEnum {

    DAILY("DAILY"),
    WEEKLY("WEEKLY"),
    MONTHLY("MONTHLY");

    private final String key;

    private EnumTransferInterval(String key) {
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

    public static EnumTransferInterval parseByKey(String key) {
        return (EnumTransferInterval) EnumUtil.parseByKey(EnumTransferInterval.class, key);
    }
    
}