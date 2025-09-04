package com.aktie.feira.domain.usecases.cnpj;

import java.util.Objects;

import com.aktie.feira.domain.dtos.utils.CnpjDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.repositories.external.ICnpjClient;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * 
 * @author Wellynton Spagnol
 */
public class FindCnpjData {

    private ICnpjClient repository;

    private ICompanyRepository companyRepository;

    public FindCnpjData(ICnpjClient repository, ICompanyRepository companyRepository) {
        this.repository = repository;
        this.companyRepository = companyRepository;
    }

    public CnpjDTO execute(String cnpj) {

        if (StringUtil.isNullOrEmpty(cnpj)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "cnpj");
        }

        String cleanCnpj = cnpj.replaceAll("[^0-9]", "");

        if (cleanCnpj.length() != 14) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "CNPJ com 14 dígitos");
        }

        var queryField = Utils.toQueryField("document", Utils.encryptData(cleanCnpj));

        var existingCompany = companyRepository.findFirstBy(queryField);

        if (Objects.nonNull(existingCompany)) {
            throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "CNPJ");
        }

        var externalData = repository.findByCnpj(cleanCnpj);

        if (Objects.isNull(externalData)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "CNPJ");
        }

        return externalData;
    }

}
