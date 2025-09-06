package com.aktie.feira.service;

import java.util.List;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.usecases.fair.CreateFair;
import com.aktie.feira.domain.usecases.fair.DisableFair;
import com.aktie.feira.domain.usecases.fair.FindFairBy;
import com.aktie.feira.domain.usecases.fair.ListFairBy;
import com.aktie.feira.domain.usecases.fair.PerformValidation;
import com.aktie.feira.domain.usecases.fair.UpdateMainInfoFair;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class FairService extends AbstractService {

    @Transactional
    public void create(FairDTO dto) {
        new CreateFair(pgFairRepo).execute(dto);
    }

    @Transactional
    public FairDTO updateMainInfoFair(FairDTO dto) {
        return new UpdateMainInfoFair(pgFairRepo).execute(dto);
    }

    @Transactional
    public FairDTO disable(String id) {
        return new DisableFair(pgFairRepo).execute(id);
    }

    public FairDTO findById(String fairId) {

        if (StringUtil.isNullOrEmpty(fairId)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "userId");
        }

        var query = List.of(new QueryFieldInfoVO("id", Utils.getUUIDfromStr(fairId)));

        return new FindFairBy(pgFairRepo).execute(query, true);
    }

    public List<FairDTO> findByCityState(String city, String state) {

        if (StringUtil.isNullOrEmpty(city)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "city");
        }

        if (StringUtil.isNullOrEmpty(state)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "state");
        }

        var query = List.of(
                new QueryFieldInfoVO("address.city", city),
                new QueryFieldInfoVO("address.state", state),
                new QueryFieldInfoVO("validationPerformed", true));

        return new ListFairBy(pgFairRepo).execute(query, false);
    }

    @Transactional
    public void performValidate(String fairId) {
        new PerformValidation(pgFairRepo).execute(fairId);
    }
}
