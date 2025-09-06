package com.aktie.feira.infra.acquirer.pagarme.mapper;

import java.util.ArrayList;

import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeSplitDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeSplitRuleDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeSplitRuleOptionsDTO;

public class PagarmeSplitMapper {
    
    public static PagarmeSplitDTO toPagarme(SplitOrderDTO splitOrderDTO) {

        var pgmeSplit = new PagarmeSplitDTO();
        pgmeSplit.setSplit(new ArrayList<>());

        splitOrderDTO.getRules().forEach(rule -> {
            var pgmeSplitRule = new PagarmeSplitRuleDTO();
            var pgmeSplitRuleOptions = new PagarmeSplitRuleOptionsDTO();

            if (rule.getAcquirerRecipientId() == null) {
                throw new IllegalArgumentException("Recipient ID cannot be null in split rules");
            }

            pgmeSplitRuleOptions.setChargeBackLiable(rule.isChageBackLiable());
            pgmeSplitRuleOptions.setChargeProcessingFee(rule.isProcessingFee());
            pgmeSplitRuleOptions.setChargeRemainderFee(rule.isRemainderFee());
            
            pgmeSplitRule.setRecipientId(rule.getAcquirerRecipientId());
            pgmeSplitRule.setAmount(NumericUtil.decimalToIntegerValue(rule.getAmount()));
            pgmeSplitRule.setOptions(pgmeSplitRuleOptions);
            pgmeSplitRule.setType("percentage");

            pgmeSplit.getSplit().add(pgmeSplitRule);
        });

        return pgmeSplit;
    }

}
