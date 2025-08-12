package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumPlanStatus;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class CompanyBO {

    private UuidVO id;

    private String companyName;

    private String tradingName;

    private String phone;

    private String email;

    private BigDecimal annualRevenue;

    private String document;

    private AddressBO address;

    private CompanyOwnerBO owner;

    private List<FairBO> fairs;

    private AcquirerConfigBO aquirerConfig;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private LocalDateTime disabledAt;

    private List<CompanyPlanBO> plans;

    private boolean active;

    private boolean organization;

    public CompanyBO(Builder builder) {
        this.id = builder.id;
        this.companyName = builder.companyName;
        this.tradingName = builder.tradingName;
        this.phone = builder.phone;
        this.email = builder.email;
        this.annualRevenue = builder.annualRevenue;
        this.document = builder.document;
        this.address = builder.address;
        this.owner = builder.owner;
        this.fairs = builder.fairs;
        this.aquirerConfig = builder.aquirerConfig;
        this.createAt = builder.createAt;
        this.updateAt = builder.updateAt;
        this.disabledAt = builder.disabledAt;
        this.plans = builder.plans;
        this.active = builder.active;
        this.organization = builder.organization;

        validate();
    }

    public static class Builder {
        private UuidVO id;
        private String companyName;
        private String tradingName;
        private String phone;
        private String email;
        private BigDecimal annualRevenue;
        private String document;
        private AddressBO address;
        private CompanyOwnerBO owner;
        private List<FairBO> fairs;
        private AcquirerConfigBO aquirerConfig;
        private LocalDateTime createAt;
        private LocalDateTime updateAt;
        private LocalDateTime disabledAt;
        private List<CompanyPlanBO> plans;
        private boolean active;
        private boolean organization;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withCompanyName(String companyName) {
            this.companyName = companyName;
            return this;
        }

        public Builder withTradingName(String tradingName) {
            this.tradingName = tradingName;
            return this;
        }

        public Builder withPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder withEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder withAnnualRevenue(BigDecimal annualRevenue) {
            this.annualRevenue = annualRevenue;
            return this;
        }

        public Builder withDocument(String document) {
            this.document = document;
            return this;
        }

        public Builder withAddress(AddressBO address) {
            this.address = address;
            return this;
        }

        public Builder withOwner(CompanyOwnerBO owner) {
            this.owner = owner;
            return this;
        }

        public Builder withFairs(List<FairBO> fairs) {
            this.fairs = fairs;
            return this;
        }

        public Builder withAquirerConfig(AcquirerConfigBO aquirerConfig) {
            this.aquirerConfig = aquirerConfig;
            return this;
        }

        public Builder withCreateAt(LocalDateTime createAt) {
            this.createAt = createAt;
            return this;
        }

        public Builder withUpdateAt(LocalDateTime updateAt) {
            this.updateAt = updateAt;
            return this;
        }

        public Builder withDisabledAt(LocalDateTime disabledAt) {
            this.disabledAt = disabledAt;
            return this;
        }

        public Builder withActive(boolean active) {
            this.active = active;
            return this;
        }

        public Builder withOrganization(boolean organization) {
            this.organization = organization;
            return this;
        }

        public Builder withPlans(List<CompanyPlanBO> plans) {
            this.plans = plans;
            return this;
        }

        public CompanyBO build() {
            return new CompanyBO(this);
        }
    }

    public void encryptSensitiveData() {
        this.companyName = Utils.encryptData(companyName);
        this.tradingName = Utils.encryptData(tradingName);
        this.phone = Utils.encryptData(phone);
        this.email = Utils.encryptData(email);
        this.document = Utils.encryptData(document);

        this.owner.encryptSensitiveData();

        if (this.address != null) {
            this.address.encryptSensitiveData();
        }

    }

    public void decryptSensitiveData() {
        this.companyName = Utils.decryptData(companyName);
        this.tradingName = Utils.decryptData(tradingName);
        this.phone = Utils.decryptData(phone);
        this.email = Utils.decryptData(email);
        this.document = Utils.decryptData(document);

        this.owner.decryptSensitiveData();

        if (this.address != null) {
            this.address.decryptSensitiveData();
        }

    }

    public void updatePlan(CompanyPlanBO plan) {
        if (ListUtil.isNullOrEmpty(this.plans)) {
            this.plans = new ArrayList<>();
        } else {
            var currentActivePlan = this.getCurrentPlan();

            if (Objects.nonNull(plan)) {
                currentActivePlan.update(EnumPlanStatus.CHANGED);
            }
        }

        this.plans.add(plan);
    }

    public CompanyPlanBO getCurrentPlan() {
        if (ListUtil.isNullOrEmpty(this.plans)) {
            return null;
        }

        this.plans.sort((p1, p2) -> {
            return p2.getCreatedAt().getValue().compareTo(p1.getCreatedAt().getValue());
        });

        return ListUtil.first(this.plans);
    }

    public void validate() {

        if (organization) {

            if (StringUtil.isNullOrEmpty(companyName)) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Nome da empresa");
            }

            if (StringUtil.isNullOrEmpty(document)) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Documento da empresa");
            }

            if (StringUtil.isNullOrEmpty(email)) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Email da empresa");
            }

            if (StringUtil.isNullOrEmpty(phone)) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone da empresa");
            }

            if (address == null) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Endereço da empresa");
            }

            if (annualRevenue == null || annualRevenue.compareTo(BigDecimal.ZERO) < 0) {
                throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "Receita anual");
            }
        }

        if (StringUtil.isNullOrEmpty(tradingName)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Nome da empresa");
        }

        if (owner == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Dono da empresa");
        }

    }

    public UuidVO getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getTradingName() {
        return tradingName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getAnnualRevenue() {
        return annualRevenue;
    }

    public String getDocument() {
        return document;
    }

    public AddressBO getAddress() {
        return address;
    }

    public List<FairBO> getFairs() {
        return fairs;
    }

    public AcquirerConfigBO getAquirerConfig() {
        return aquirerConfig;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public CompanyOwnerBO getOwner() {
        return owner;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isOrganization() {
        return organization;
    }

    public List<CompanyPlanBO> getPlans() {
        return plans;
    }

}