package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.PoiConfigBO;

/**
 *
 * @author WSpagnol
 */
public interface IPoiConfigRepository {
    PoiConfigBO createPoiConfig(PoiConfigBO bo);

    PoiConfigBO mergePoiConfig(PoiConfigBO bo);
}
