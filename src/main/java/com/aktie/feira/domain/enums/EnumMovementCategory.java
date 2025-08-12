package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumMovementCategory implements IEnum {

    OWN_PRODUCT("OWN_PRODUCT"),
    THIRD_PARTIE("THIRD_PARTIE"),
    LOSS_DECOMPOSITION("LOSS_DECOMPOSITION"),
    CEASA_DONATION("CEASA_DONATION"),
    DAILY_SALE("DAILY_SALE");

    private final String key;

    private EnumMovementCategory(String key) {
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

    public static EnumMovementCategory parseByKey(String key) {
        return (EnumMovementCategory) EnumUtil.parseByKey(EnumMovementCategory.class, key);
    }
    
}
