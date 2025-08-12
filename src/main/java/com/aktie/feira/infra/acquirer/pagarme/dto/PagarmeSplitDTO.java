package com.aktie.feira.infra.acquirer.pagarme.dto;

import java.util.List;

public class PagarmeSplitDTO {
    
    private List<PagarmeSplitRuleDTO> split;

    public List<PagarmeSplitRuleDTO> getSplit() {
        return split;
    }

    public void setSplit(List<PagarmeSplitRuleDTO> split) {
        this.split = split;
    }

}
