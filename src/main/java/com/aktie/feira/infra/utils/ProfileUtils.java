package com.aktie.feira.infra.utils;

import io.quarkus.runtime.configuration.ConfigUtils;

public class ProfileUtils {
    
    public static boolean isDevProfile() {
        return ConfigUtils.isProfileActive("dev");
    }

}
