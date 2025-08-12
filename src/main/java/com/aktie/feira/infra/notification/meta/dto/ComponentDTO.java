package com.aktie.feira.infra.notification.meta.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class ComponentDTO {

    private String type;

    @JsonbProperty("sub_type")
    private String subType;

    private String index;

    private List<ParameterDTO> parameters;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSubType() {
        return subType;
    }

    public void setSubType(String subType) {
        this.subType = subType;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public List<ParameterDTO> getParameters() {
        return parameters;
    }

    public void setParameters(List<ParameterDTO> parameters) {
        this.parameters = parameters;
    }

}
