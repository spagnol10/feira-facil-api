package com.aktie.feira.infra.cnpj.dto;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * 
 * @author Wellynton Spagnol
 */
public class ExternalCnpjDataDTO {

    @JsonbProperty("razao_social")
    private String razaoSocial;

    private ExternalCnpjCompanyDataDTO estabelecimento;

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public ExternalCnpjCompanyDataDTO getEstabelecimento() {
        return estabelecimento;
    }

    public void setEstabelecimento(ExternalCnpjCompanyDataDTO estabelecimento) {
        this.estabelecimento = estabelecimento;
    }

}
