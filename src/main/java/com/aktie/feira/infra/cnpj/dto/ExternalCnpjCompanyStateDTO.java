package com.aktie.feira.infra.cnpj.dto;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * 
 * @author Wellynton Spagnol
 */
public class ExternalCnpjCompanyStateDTO {

    private Integer id;

    private String nome;

    private String sigla;

    @JsonbProperty("ibge_id")
    private Integer idIbge;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public Integer getIdIbge() {
        return idIbge;
    }

    public void setIdIbge(Integer idIbge) {
        this.idIbge = idIbge;
    }

}
