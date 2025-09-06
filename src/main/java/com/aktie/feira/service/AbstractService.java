package com.aktie.feira.service;

import com.aktie.feira.infra.cloudinary.repositories.CloudinaryCdnRepository;
import com.aktie.feira.infra.database.postgres.repositories.*;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.infra.acquirer.pagarme.repositories.PagarMeRecipientRepository;
import com.aktie.feira.infra.acquirer.pagarme.repositories.PagarMeTransactionRepository;
import com.aktie.feira.infra.cnpj.repositories.CnpjRepository;
import com.aktie.feira.infra.notification.meta.repositories.WhatsAppSendPhoneTokenRepository;
import com.aktie.feira.infra.smtp.EmailStrategyProvider;
import com.aktie.feira.infra.utils.ProfileUtils;

import jakarta.inject.Inject;

/**
 * @author WSpagnol
 */
public abstract class AbstractService {

    @Inject
    PgUserRepository pgUserRepo;

    @Inject
    PgFairRepository pgFairRepo;

    @Inject
    PgProductRepository pgProductRepo;

    @Inject
    PgCompanyRepository pgCompanyRepo;

    @Inject
    PgBankAccountRepository pgBankAccRepo;

    @Inject
    PgAcquirerConfigRepository pgAcquirerConfRepo;

    @Inject
    PgTransferConfigRepository pgTrxConfRepo;

    @Inject
    PgAnticipationConfigRepository pgAnticipationConfRepo;

    @Inject
    PgPoiConfigRepository pgPoiConfRepo;

    @Inject
    PgStockRepository pgStockRepo;

    @Inject
    PgStockMovementRepository pgStockMovRepo;

    @Inject
    PgSalePeriodRepository pgSalePeriodRepo;

    @Inject
    PgOrderRepository pgOrderRepo;

    @Inject
    PgPoiEventRepository pgPoiEventRepo;

    @Inject
    PgSplitOrderRuleRepository pgSplitOrderRuleRepo;

    @Inject
    PagarMeTransactionRepository pagarMeTrxRepo;

    @Inject
    PagarMeRecipientRepository pagarMeRecipientRepo;

    @Inject
    PgTokenRepository pgTokenRepo;
    
    @Inject
    PgCompanyPlanRepository pgCompanyPlanRepository;
    
    @Inject
    EmailStrategyProvider emailStrategyProvider;

    @Inject
    WhatsAppSendPhoneTokenRepository whatsPhoneTokenRepo;

    @Inject
    CnpjRepository cnpjRepository;

    @Inject
    PgCompanySplitRepository companySplitRepository;

    @Inject
    CloudinaryCdnRepository cloudinaryCdnRepo;

    @ConfigProperty(name = "default.product.image.url")
    protected String defaultProductImageUrl;

    @ConfigProperty(name = "local.key")
    protected String localKey;

    @ConfigProperty(name = "front.key")
    protected String frontKey;

    public boolean isSiteFeiraFacil(String origin) {
        if (ProfileUtils.isDevProfile()) {
            return true;
        }

        return StringUtil.isNotNullOrEmpty(origin) && origin.contains("feira-facil");
    }

    public boolean isExpectedLocalKey(String key) {
        return Utils.addBasicTokenType(localKey).equals(key);
    }

    public boolean isExpectedFrontKey(String key) {
        return Utils.addBasicTokenType(frontKey).equals(key);
    }

}
