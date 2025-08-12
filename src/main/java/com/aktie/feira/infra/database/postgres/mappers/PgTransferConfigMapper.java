package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.TransferConfigBO;
import com.aktie.feira.infra.database.postgres.model.PgTransferConfig;

/**
 * @author WSpagnol
 */
public class PgTransferConfigMapper {

    public static PgTransferConfig toEntity(TransferConfigBO bo) {
        var panache = new PgTransferConfig();

        panache.setId(bo.getId());
        panache.setEnabled(bo.isEnabled());
        panache.setTransferInterval(bo.getTransferInterval());
        panache.setTransferDay(bo.getTransferDay());

        return panache;
    }

    public static TransferConfigBO toDomain(PgTransferConfig entity) {
        return new TransferConfigBO.Builder()
                .withId(entity.getId())
                .withEnabled(entity.isEnabled())
                .withTransferInterval(entity.getTransferInterval())
                .withTransferDay(entity.getTransferDay())
                .build();
    }
}
