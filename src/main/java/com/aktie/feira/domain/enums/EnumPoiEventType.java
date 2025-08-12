package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumPoiEventType implements IEnum {

    REQUEST("REQUEST"),
    REQUEST_ROLL("REQUEST_ROLL"),
    CHANGE("CHANGE"),
    RETURN("RETURN"),
    SEND_TO_CLIENT("SEND_TO_CLIENT"),
    ACTIVED("ACTIVED"),
    COLLECTED("COLLECTED"),
    CHANGED("CHANGED");

    private final String key;

    private EnumPoiEventType(String key) {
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

    public static EnumPoiEventType parseByKey(String key) {
        return (EnumPoiEventType) EnumUtil.parseByKey(EnumPoiEventType.class, key);
    }
    
}