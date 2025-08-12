package com.aktie.feira.infra.notification.meta.dto;

import java.util.List;

public class TemplateDTO {

    private String name;

    private LanguageDTO language;

    private List<ComponentDTO> components;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LanguageDTO getLanguage() {
        return language;
    }

    public void setLanguage(LanguageDTO language) {
        this.language = language;
    }

    public List<ComponentDTO> getComponents() {
        return components;
    }

    public void setComponents(List<ComponentDTO> components) {
        this.components = components;
    }
    
}
