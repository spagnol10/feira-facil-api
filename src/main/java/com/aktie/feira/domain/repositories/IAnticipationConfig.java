package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.AnticipationConfigBO;

/**
 *
 * @author WSpagnol
 */
public interface IAnticipationConfig {
    AnticipationConfigBO createAntecipationConfig(AnticipationConfigBO bo);

    AnticipationConfigBO mergeAntecipationConfig(AnticipationConfigBO bo);
}
