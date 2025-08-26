package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumProductCategory implements IEnum {

    FRUITS("FRUITS", "Frutas"),
    VEGETABLES("VEGETABLES", "Hortaliças"),
    LEGUMES("LEGUMES", "Legumes"),
    HERBS_SPICES("HERBS_SPICES", "Ervas e Temperos"),
    HOMEMADE_PRODUCTION("HOMEMADE_PRODUCTION", "Produção Caseira"),
    CEREALS_GRAINS("CEREALS_GRAINS", "Grãos e Cereais"),
    CRAFTS("CRAFTS", "Artesanato"),
    FLOWERS("FLOWERS", "Flores");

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
        return (EnumProductCategory) EnumUtil.parseByKey(EnumProductCategory.class, key);
    }

}
