package com.aktie.feira.infra.cnpj.dto;

import java.util.Objects;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * 
 * @author Wellynton Spagnol
 */
public class ExternalCnpjCompanyDataDTO {

    private String cnpj;

    @JsonbProperty("nome_fantasia")
    private String nomeFantasia;

    private String email;

    @JsonbProperty("ddd1")
    private String ddd;

    @JsonbProperty("telefone1")
    private String telefone;

    private String logradouro;

    private String numero;

    private String complemento;

    private String bairro;

    private String cep;

    private ExternalCnpjCompanyStateDTO estado;

    private ExternalCnpjCompanyCityDTO cidade;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public ExternalCnpjCompanyStateDTO getEstado() {
        return estado;
    }

    public void setEstado(ExternalCnpjCompanyStateDTO estado) {
        this.estado = estado;
    }

    public ExternalCnpjCompanyCityDTO getCidade() {
        return cidade;
    }

    public void setCidade(ExternalCnpjCompanyCityDTO cidade) {
        this.cidade = cidade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTelefoneFormatado() {
        return Objects.nonNull(ddd) && Objects.nonNull(telefone)
                ? ddd.concat(telefone)
                : null;
    }

}
