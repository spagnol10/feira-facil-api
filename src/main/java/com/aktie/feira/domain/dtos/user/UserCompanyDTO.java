package com.aktie.feira.domain.dtos.user;

/**
 * @author WSpagnol
 */
public class UserCompanyDTO {

    private String document;

    private String name;

    private String id;

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String companyId) {
        this.id = companyId;
    }
}
