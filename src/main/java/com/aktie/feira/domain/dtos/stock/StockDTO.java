package com.aktie.feira.domain.dtos.stock;

import java.util.List;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.vo.CreatedAtVO;

/**
 * @author WSpagnol
 */
public class StockDTO {

    private Integer id;

    private String companyId;

    private CompanyDTO company;

    private List<StockMovementDTO> stockMovements;

    private CreatedAtVO createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String idCompany) {
        this.companyId = idCompany;
    }

    public List<StockMovementDTO> getStockMovements() {
        return stockMovements;
    }

    public void setStockMovements(List<StockMovementDTO> stockMovements) {
        this.stockMovements = stockMovements;
    }

    public CompanyDTO getCompany() {
        return company;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }

    public CreatedAtVO getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(CreatedAtVO createdAt) {
        this.createdAt = createdAt;
    }
    
}
