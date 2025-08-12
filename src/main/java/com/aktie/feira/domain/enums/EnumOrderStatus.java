package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumOrderStatus implements IEnum {

    WAITING_PAYMENT("Aguardando Pagamento"),
    PARTIAL_PAYMENT("Pagamento Parcial"),
    REVERSED("Estornado"),
    PAID("Pago"),
    CANCELED("Cancelado");

    private final String key;

    private EnumOrderStatus(String key) {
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

    public static EnumOrderStatus parseByKey(String key) {
        return (EnumOrderStatus) EnumUtil.parseByKey(EnumOrderStatus.class, key);
    }

}
