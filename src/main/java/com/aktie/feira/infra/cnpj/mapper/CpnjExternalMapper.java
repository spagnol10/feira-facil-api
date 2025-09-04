package com.aktie.feira.infra.cnpj.mapper;

import com.aktie.feira.domain.dtos.utils.CnpjDTO;
import com.aktie.feira.infra.cnpj.dto.ExternalCnpjDataDTO;

public class CpnjExternalMapper {

    public static CnpjDTO toCnpjDTO(ExternalCnpjDataDTO externalData) {

        if (externalData == null) {
            return null;
        }

        CnpjDTO cnpjDTO = new CnpjDTO();

        cnpjDTO.setRazaoSocial(externalData.getRazaoSocial());
        cnpjDTO.setCnpj(externalData.getEstabelecimento().getCnpj());
        cnpjDTO.setEmail(externalData.getEstabelecimento().getEmail());
        cnpjDTO.setTelefone(externalData.getEstabelecimento().getTelefoneFormatado());
        cnpjDTO.setNomeFantasia(externalData.getEstabelecimento().getNomeFantasia());
        cnpjDTO.setLogradouro(externalData.getEstabelecimento().getLogradouro());
        cnpjDTO.setNumero(externalData.getEstabelecimento().getNumero());
        cnpjDTO.setComplemento(externalData.getEstabelecimento().getComplemento());
        cnpjDTO.setBairro(externalData.getEstabelecimento().getBairro());
        cnpjDTO.setCep(externalData.getEstabelecimento().getCep());
        cnpjDTO.setUf(externalData.getEstabelecimento().getEstado().getSigla());
        cnpjDTO.setMunicipio(externalData.getEstabelecimento().getCidade().getNome());

        return cnpjDTO;
    }

}
