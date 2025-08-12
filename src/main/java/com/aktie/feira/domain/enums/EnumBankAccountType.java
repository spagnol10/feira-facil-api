package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumBankAccountType implements IEnum {

    CHECKING("CHECKING"),
    SAVINGS("SAVINGS");

    private final String key;

    private EnumBankAccountType(String key) {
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

    public static EnumBankAccountType parseByKey(String key) {
        return (EnumBankAccountType) EnumUtil.parseByKey(EnumBankAccountType.class, key);
    }

}