package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumCardTransactionStatus implements IEnum {
    
    PAID("PAGO"),
    CANCELED("CANCELADO");

    private final String key;

    private EnumCardTransactionStatus(String key) {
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

    public static EnumCardTransactionStatus parseByKey(String key) {
        return (EnumCardTransactionStatus) EnumUtil.parseByKey(EnumCardTransactionStatus.class, key);
    }

}
