package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumPoiDeviceStatus implements IEnum {

    ACTIVE("ACTIVE"),
    PENDING_ACTIVATION("PENDING_ACTIVATION"),
    DISABLED("DISABLED"),
    LOST("LOST"),;

    private final String key;

    private EnumPoiDeviceStatus(String key) {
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

    public static EnumPoiDeviceStatus parseByKey(String key) {
        return (EnumPoiDeviceStatus) EnumUtil.parseByKey(EnumPoiDeviceStatus.class, key);
    }

}