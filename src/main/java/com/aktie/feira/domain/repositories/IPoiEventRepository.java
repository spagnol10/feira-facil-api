package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.PoiEventBO;

public interface IPoiEventRepository {

    PoiEventBO createPoiEvent(PoiEventBO bo);

    PoiEventBO updatePoiEvent(PoiEventBO bo);
}
