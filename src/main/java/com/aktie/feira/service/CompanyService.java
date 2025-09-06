package com.aktie.feira.service;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.dtos.utils.CnpjDTO;
import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.acquirer.PoiEventDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumPlanType;
import com.aktie.feira.domain.usecases.cnpj.FindCnpjData;
import com.aktie.feira.domain.usecases.company.*;
import com.aktie.feira.domain.usecases.fair.ListFairBy;
import com.aktie.feira.domain.usecases.split.CreateCompanySplit;
import com.aktie.feira.domain.usecases.stock.CreateStock;
import com.aktie.feira.domain.usecases.user.AddCompanyUser;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.presenters.dtos.response.CreateCompanyResDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class CompanyService extends AbstractService {

    @Transactional
    public CreateCompanyResDTO create(CompanyDTO dto, String strUserId) {
        var create = new CreateCompany(pgCompanyRepo, pgFairRepo);
        var addUserToCompany = new AddCompanyUser(pgUserRepo);
        var addCompanyPlan = new AddCompanyPlan(pgCompanyRepo, pgCompanyPlanRepository);
        var createStock = new CreateStock(pgStockRepo);

        //TODO - FRONT DEVE ENVIAR O CODIGO DO PLANO SELECIONADO
        dto.setPlan(null);

        var createdCompany = create.execute(dto);

        addUserToCompany.execute(createdCompany, strUserId);

        //TODO - PARA DAI AQUI ADICIONAR O PLANO SELECIONADO HA EMPRESA
        addCompanyPlan.execute(createdCompany.getId(), EnumPlanType.WITH_POS_SUBSCRIPTION);


        //CRIAR STOCK AO CRIAR A EMPRESA
        createStock.execute(createdCompany);

        return new CreateCompanyResDTO(
                createdCompany.getId(),
                createdCompany.getCompanyName(),
                createdCompany.getDocument(),
                LocalDateTime.now());
    }

    public CompanyDTO findById(String strId) {
        var id = Utils.getUUIDfromStr(strId);

        var query = List.of(new QueryFieldInfoVO("id", id));
        var findCompanyBy = new FindCompanyBy(pgCompanyRepo);

        var company = findCompanyBy.execute(query, true);

        company.setAcquirerConfig(null);

        return company;
    }

    @Transactional
    public CompanyDTO updateMainInfoCompany(CompanyDTO dto) {
        List<String> fairsId = dto.getFairsId();

        if (fairsId != null && !fairsId.isEmpty()) {
            var queryFields = fairsId.stream()
                    .map(id -> new QueryFieldInfoVO("id", UUID.fromString(id)))
                    .collect(Collectors.toList());

            var findFairById = new ListFairBy(pgFairRepo);

            dto.setFairs(findFairById.execute(queryFields, true));
        }

        var updateCompany = new UpdateMainInfoCompany(pgCompanyRepo);

        return updateCompany.execute(dto);
    }

    public AcquirerConfigDTO findByCompanyId(String strId) {
        var id = Utils.getUUIDfromStr(strId);

        var query = List.of(new QueryFieldInfoVO("company.id", id));
        var findAcquirerConfigBy = new FindAcquirerConfigBy(pgAcquirerConfRepo);

        var acquirerConfig = findAcquirerConfigBy.execute(query, true);

        acquirerConfig.setCompany(null);

        return acquirerConfig;
    }

    @Transactional
    public void disable(String companyId) {
        new DisableCompany(pgCompanyRepo).execute(companyId);
    }

    @Transactional
    public AcquirerConfigDTO createConfig(String companyId, AcquirerConfigDTO dto) {
        final var createConfig = new CreateAcquirerConfig(pgAcquirerConfRepo, pgCompanyRepo, pagarMeRecipientRepo);

        final var createdDto = createConfig.execute(dto, companyId);

        final CreateCompanySplit createCompanySplit = new CreateCompanySplit(companySplitRepository);
        createCompanySplit.execute(createdDto);

        return createdDto;
    }

    @Transactional
    public AcquirerConfigDTO updateConfig(Integer id, AcquirerConfigDTO dto) {
        var findAcquirerConfigBy = new FindAcquirerConfigBy(pgAcquirerConfRepo);
        var aquirerConfig = findAcquirerConfigBy.execute(Utils.toQueryField("id", id), true);

        if (aquirerConfig == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "AcquirerConfig");
        }

        if (dto.getBankAccount() != null) {
            var updateBankAccount = new UpdateBankAccount(pgBankAccRepo);
            dto.setBankAccount(updateBankAccount.execute(dto.getBankAccount()));
        }
        if (dto.getTransferConfig() != null) {
            var updateTransferConfig = new UpdateTransferConfig(pgTrxConfRepo);
            dto.setTransferConfig(updateTransferConfig.execute(dto.getTransferConfig()));
        }
        if (dto.getAnticipationConfig() != null) {
            var updateAnticipationConfig = new UpdateAnticipationConfig(pgAnticipationConfRepo);
            dto.setAnticipationConfig(updateAnticipationConfig.execute(dto.getAnticipationConfig()));
        }

        var updateConfig = new UpdateAcquirerConfig(pgAcquirerConfRepo);

        return updateConfig.execute(aquirerConfig, dto);
    }

    @Transactional
    public PoiEventDTO createPoiEvent(PoiEventDTO dto) {
        return new CreatePoiEvent(pgPoiEventRepo).execute(dto);
    }

    public CnpjDTO findCnpjData(String cnpj) {
        var findCnpjData = new FindCnpjData(cnpjRepository, pgCompanyRepo);

        return findCnpjData.execute(cnpj);
    }

    //
    // // Associar evento com POS
    // @Transactional
    // public void associatePoiWithEvent(String eventId, String serial) {
    // UUID eventUUID = UUID.fromString(eventId);
    // Poi poi = poiRepository.findBySerial(serial);
    //
    // if (poi != null) {
    // poi.setStatus("PENDING_ACTIVATION");
    // PoiEvent poiEvent = new PoiEvent();
    // poiEvent.setPoi(poi);
    // poiEvent.setEventId(eventUUID);
    // poiEventRepository.save(poiEvent);
    // }
    // }
    //
    // @Transactional
    // public void activatePoi(String serialNumber, String description) {
    // Poi poi = poiRepository.findBySerial(serialNumber);
    //
    // if (poi != null) {
    // poi.setStatus("ACTIVE");
    //
    // PoiEvent activationEvent = new PoiEvent();
    // activationEvent.setPoi(poi);
    // activationEvent.setType("ACTIVED");
    // activationEvent.setDescription(description);
    // poiEventRepository.save(activationEvent);
    // }
    // }
}