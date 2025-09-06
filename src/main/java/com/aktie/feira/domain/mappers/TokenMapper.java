package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.user.ConfirmTokenDTO;
import com.aktie.feira.domain.entities.TokenBO;
import com.aktie.feira.domain.vo.UuidVO;

public class TokenMapper {

    public static ConfirmTokenDTO toDTO(TokenBO bo) {
        ConfirmTokenDTO dto = new ConfirmTokenDTO();

        dto.setId(bo.getId().getValue().toString());
        dto.setToken(bo.getToken());
        dto.setEmail(bo.getEmail());
        dto.setExpiryDate(bo.getExpiryDate());

        return dto;
    }

    public static TokenBO toBO(ConfirmTokenDTO dto) {
        return new TokenBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withToken(dto.getToken())
                .withEmail(dto.getEmail())
                .withExpiryDate(dto.getExpiryDate())
                .build();
    }
}
