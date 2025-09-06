package com.aktie.feira.domain.dtos;

import com.aktie.feira.domain.dtos.acquirer.*;
import com.aktie.feira.domain.enums.EnumAcquirerStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AcquirerConfigDTOTest {

    @Test
    void testGettersAndSetters() {
        AcquirerConfigDTO dto = new AcquirerConfigDTO();

        dto.setId(1);
        assertEquals(1, dto.getId());

        dto.setAcquirerId("ACQ123");
        assertEquals("ACQ123", dto.getAcquirerId());

        dto.setStatus(EnumAcquirerStatus.ACTIVE);
        assertEquals(EnumAcquirerStatus.ACTIVE, dto.getStatus());

        BankAccountDTO bankAccount = new BankAccountDTO();
        dto.setBankAccount(bankAccount);
        assertEquals(bankAccount, dto.getBankAccount());

        TransferConfigDTO transferConfig = new TransferConfigDTO();
        dto.setTransferConfig(transferConfig);
        assertEquals(transferConfig, dto.getTransferConfig());

        AntecipationConfigDTO anticipationConfig = new AntecipationConfigDTO();
        dto.setAnticipationConfig(anticipationConfig);
        assertEquals(anticipationConfig, dto.getAnticipationConfig());

        PoiConfigDTO poiConfig = new PoiConfigDTO();
        dto.setPoiConfig(poiConfig);
        assertEquals(poiConfig, dto.getPoiConfig());

        LocalDateTime now = LocalDateTime.now();
        dto.setCreatedAt(now);
        assertEquals(now, dto.getCreatedAt());
    }
}