package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumRole implements IEnum {

    CUSTOMER("CUSTOMER", "Cliente"),
    ADMIN("ADMIN", "Administrador"),
    SELLER("SELLER", "Vendedor");

    private String key;

    private String description;

    private EnumRole(String key, String description) {
        this.key = key;
        this.description = description;
    }

    @Override
    public String getKey() {
        return key;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean containsInEnum(String key) {
        return parseByKey(key) != null;
    }

    public static EnumRole parseByKey(String key) {
        return (EnumRole) EnumUtil.parseByKey(EnumRole.class, key);
    }

}
