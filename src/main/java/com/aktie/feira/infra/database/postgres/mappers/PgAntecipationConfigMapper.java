package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.AnticipationConfigBO;
import com.aktie.feira.infra.database.postgres.model.PgAntecipationConfig;

/**
 * @author WSpagnol
 */
public class PgAntecipationConfigMapper {

    public static PgAntecipationConfig toEntity(AnticipationConfigBO bo) {
        var panache = new PgAntecipationConfig();

        panache.setId(bo.getId());
        panache.setEnabled(bo.isEnabled());
        panache.setVolumePercentage(bo.getVolumePercentage());
        panache.setDays(bo.getDays());

        return panache;
    }

    public static AnticipationConfigBO toDomain(PgAntecipationConfig entity) {
        return new AnticipationConfigBO.Builder()
                .withId(entity.getId())
                .withEnabled(entity.isEnabled())
                .withVolumePercentage(entity.getVolumePercentage())
                .withDays(entity.getDays())
                .build();
    }
}
