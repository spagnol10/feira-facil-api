package com.aktie.feira.domain.dtos.acquirer;

import java.time.LocalDateTime;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.enums.EnumAcquirerStatus;

/**
 * @author WSpagnol
 */
public class AcquirerConfigDTO {

    private Integer id;

    private String acquirerId;

    private EnumAcquirerStatus status;

    private BankAccountDTO bankAccount;

    private TransferConfigDTO transferConfig;

    private AntecipationConfigDTO anticipationConfig;

    private PoiConfigDTO poiConfig;

    private LocalDateTime createdAt;

    private CompanyDTO company;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAcquirerId() {
        return acquirerId;
    }

    public void setAcquirerId(String acquirerId) {
        this.acquirerId = acquirerId;
    }

    public EnumAcquirerStatus getStatus() {
        return status;
    }

    public void setStatus(EnumAcquirerStatus status) {
        this.status = status;
    }

    public BankAccountDTO getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccountDTO bankAccount) {
        this.bankAccount = bankAccount;
    }

    public TransferConfigDTO getTransferConfig() {
        return transferConfig;
    }

    public void setTransferConfig(TransferConfigDTO transferConfig) {
        this.transferConfig = transferConfig;
    }

    public AntecipationConfigDTO getAnticipationConfig() {
        return anticipationConfig;
    }

    public void setAnticipationConfig(AntecipationConfigDTO anticipationConfig) {
        this.anticipationConfig = anticipationConfig;
    }

    public PoiConfigDTO getPoiConfig() {
        return poiConfig;
    }

    public void setPoiConfig(PoiConfigDTO poiConfig) {
        this.poiConfig = poiConfig;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public CompanyDTO getCompany() {
        return company;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }
}
