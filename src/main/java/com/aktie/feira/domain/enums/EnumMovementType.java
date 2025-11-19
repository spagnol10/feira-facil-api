package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMovementType implements IEnum {

    ENTRADA("ENTRADA"),
    SAIDA("SAIDA");

    private final String key;

    private EnumMovementType(String key) {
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

    public static EnumMovementType parseByKey(String key) {
        return (EnumMovementType) EnumUtil.parseByKey(EnumMovementType.class, key);
    }

}
