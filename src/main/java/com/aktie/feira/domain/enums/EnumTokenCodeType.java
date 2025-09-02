package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author Wellynton Spagnol
 */
public enum EnumTokenCodeType implements IEnum {

    CREATE_ACC("CREATE_ACC"),
    RESET_PASSWORD("RESET_PASSWORD");

    private final String key;

    private EnumTokenCodeType(String key) {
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

    public static EnumTokenCodeType parseByKey(String key) {
        return (EnumTokenCodeType) EnumUtil.parseByKey(EnumTokenCodeType.class, key);
    }

}
