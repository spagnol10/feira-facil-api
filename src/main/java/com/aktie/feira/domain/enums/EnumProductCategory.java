package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumProductCategory implements IEnum {

    FRUTA("FRUTA", "Frutas"),
    VERDURA("VERDURA", "Hortaliças"),
    LEGUME("LEGUME", "Legumes"),
    ERVAS_TEMPEROS("ERVAS_TEMPEROS", "Ervas e Temperos"),
    PRODUCAO_CASEIRA("PRODUCAO_CASEIRA", "Produção Caseira"),
    GRAOS("GRAOS", "Grãos e Cereais"),
    ARTESANATO("ARTESANATO", "Artesanato"),
    FLORES("FLORES", "Flores");

    private final String key;
    private final String label;

    EnumProductCategory(String key, String label) {
        this.key = key;
        this.label = label;
    }

    @Override
    public String getKey() {
        return key;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public boolean containsInEnum(String key) {
        return parseByKey(key) != null;
    }

    public static EnumProductCategory parseByKey(String key) {
        return EnumUtil.parseByKey(EnumProductCategory.class, key);
    }
}
