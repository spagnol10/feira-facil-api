package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumProductCategory implements IEnum {
    
    FRUITS("FRUITS", "Frutas"),
    VEGETABLES("VEGETABLES", "Hortaliças"),
    LEGUMES("LEGUMES", "Legumes"),
    ANIMAL_ORIGIN("ANIMAL_ORIGIN", "Origem Animal"),
    HERBS_SPICES("HERBS_SPICES", "Ervas e Temperos"),
    HOMEMADE_PRODUCTION("HOMEMADE_PRODUCTION", "Produção Caseira"),
    CEREALS_GRAINS("CEREALS_GRAINS", "Grãos e Cereais"),
    SNACKS("SNACKS", "Lanches"),
    CRAFTS("CRAFTS", "Artesanato"),
    FLOWERS("FLOWERS", "Flores"),
    HOUSEHOLD_UTENSILS("HOUSEHOLD_UTENSILS", "Utensílios Domésticos");

    private final String key;

    private final String description;

    private EnumProductCategory(String key, String description) {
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

    public static EnumProductCategory parseByKey(String key) {
        return (EnumProductCategory) EnumUtil.parseByKey(EnumProductCategory.class, key);
    }

}
