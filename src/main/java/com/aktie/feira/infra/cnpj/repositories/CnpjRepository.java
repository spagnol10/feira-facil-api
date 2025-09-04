package com.aktie.feira.infra.cnpj.repositories;

import com.aktie.feira.infra.cnpj.client.RestClientCnpj;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.aktie.feira.domain.dtos.utils.CnpjDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.external.ICnpjClient;
import com.aktie.feira.infra.cnpj.mapper.CpnjExternalMapper;
import com.aktie.feira.infra.utils.exception.AktieException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * 
 * @author Wellynton Spagnol
 */
@ApplicationScoped
public class CnpjRepository implements ICnpjClient {

    @Inject
    @RestClient
    RestClientCnpj restClient;

    @Override
    public CnpjDTO findByCnpj(String cnpj) {

        try {
            var externalData = restClient.getCnpjData(cnpj);

            return CpnjExternalMapper.toCnpjDTO(externalData);
        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "CNPJ");
        }

    }
}
