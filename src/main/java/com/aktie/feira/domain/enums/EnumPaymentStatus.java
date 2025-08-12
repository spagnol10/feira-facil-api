package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumPaymentStatus implements IEnum{
    
    PENDING("Pendente Pagamento"),
    WAIVER("Desistência do Pagamento"),
    REVERSED("Estornada"),
    PAID("Pagamento Realizado");

    private final String key;

    private EnumPaymentStatus(String key) {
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

    public static EnumPaymentStatus parseByKey(String key) {
        return (EnumPaymentStatus) EnumUtil.parseByKey(EnumPaymentStatus.class, key);
    }

}
