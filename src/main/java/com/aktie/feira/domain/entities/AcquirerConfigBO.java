package com.aktie.feira.domain.entities;

import java.util.Objects;

import com.aktie.feira.domain.enums.EnumAcquirerStatus;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumTransferInterval;
import com.aktie.feira.domain.utils.EnumUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

import io.quarkus.runtime.util.StringUtil;

public class AcquirerConfigBO {

    private Integer id;

    private String acquirerId;

    private EnumAcquirerStatus status;

    private BankAccountBO bankAccount;

    private TransferConfigBO transferConfig;

    private AnticipationConfigBO anticipationConfig;

    private PoiConfigBO poiConfig;

    private CompanyBO company;

    private AcquirerConfigBO(Builder builder) {
        this.id = builder.id;
        this.acquirerId = builder.acquirerId;
        this.status = builder.status;
        this.bankAccount = builder.bankAccount;
        this.transferConfig = builder.transferConfig;
        this.anticipationConfig = builder.anticipationConfig;
        this.poiConfig = builder.poiConfig;
        this.company = builder.company;

        validate();
    }

    public static class Builder {
        private Integer id;
        private String acquirerId;
        private EnumAcquirerStatus status;
        private BankAccountBO bankAccount;
        private TransferConfigBO transferConfig;
        private AnticipationConfigBO anticipationConfig;
        private PoiConfigBO poiConfig;
        private CompanyBO company;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withAcquirerId(String acquirerId) {
            this.acquirerId = acquirerId;
            return this;
        }

        public Builder withStatus(EnumAcquirerStatus status) {
            this.status = status;
            return this;
        }

        public Builder withBankAccount(BankAccountBO bankAccount) {
            this.bankAccount = bankAccount;
            return this;
        }

        public Builder withTransferConfig(TransferConfigBO transferConfig) {
            this.transferConfig = transferConfig;
            return this;
        }

        public Builder withAnticipationConfig(AnticipationConfigBO anticipationConfig) {
            this.anticipationConfig = anticipationConfig;
            return this;
        }

        public Builder withPoiConfig(PoiConfigBO poiConfig) {
            this.poiConfig = poiConfig;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public AcquirerConfigBO build() {
            return new AcquirerConfigBO(this);
        }
    }

    public void defineCompany(CompanyBO company) {
        this.company = company;
    }

    public void updateStatus(EnumAcquirerStatus status) {
        this.status = status;
    }

    private void validate() {
        if (Objects.isNull(bankAccount)) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "Conta Bancária");
        }

        if (Objects.isNull(transferConfig)) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "Configuração de Transferência");
        }

        if (Objects.isNull(anticipationConfig)) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "Configuração de Antecipação");
        }
        
        if (StringUtil.isNullOrEmpty(bankAccount.getHolderDocument())) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o documento do Titular da Conta Bancária");
        }

        if (StringUtil.isNullOrEmpty(bankAccount.getBank())) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o banco da Conta Bancária");
        }
        
        if (Objects.isNull(bankAccount.getType())) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o tipo da Conta Bancária");
        }

        if (StringUtil.isNullOrEmpty(bankAccount.getBranchNumber())) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o número da Agência da Conta Bancária");
        }

        if (StringUtil.isNullOrEmpty(bankAccount.getAccountNumber())) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o número da Conta Bancária");
        }

        if (StringUtil.isNullOrEmpty(bankAccount.getAccountCheckDigit())) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o dígito da Conta Bancária");
        }

        if (transferConfig.isEnabled()) {
            
            if (transferConfig.getTransferInterval() == null) {
                throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o intervalo de dias para transferências");
            }

            if (EnumUtil.isEquals(transferConfig.getTransferInterval(), EnumTransferInterval.WEEKLY) && transferConfig.getTransferDay() == null) {
                throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o intervalo de dias para transferências semanais deve ter um dia específico");
            }

            if (EnumUtil.isEquals(transferConfig.getTransferInterval(), EnumTransferInterval.MONTHLY) && transferConfig.getTransferDay() == null) {
                throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o intervalo de dias para transferências mensais deve ter um dia específico");
            }

            if (transferConfig.getTransferDay() == null ) {
                throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "o intervalo de dias para transferências");
            }

        }

        if (anticipationConfig.isEnabled()) {
            if (anticipationConfig.getDays() == null) {
                throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "os dias de antecipação");
            }
        }
    }

    public Integer getId() {
        return id;
    }

    public String getAcquirerId() {
        return acquirerId;
    }

    public EnumAcquirerStatus getStatus() {
        return status;
    }

    public BankAccountBO getBankAccount() {
        return bankAccount;
    }

    public TransferConfigBO getTransferConfig() {
        return transferConfig;
    }

    public AnticipationConfigBO getAnticipationConfig() {
        return anticipationConfig;
    }

    public PoiConfigBO getPoiConfig() {
        return poiConfig;
    }

    public CompanyBO getCompany() {
        return company;
    }

}
