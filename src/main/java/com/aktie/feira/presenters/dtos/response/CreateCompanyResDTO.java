package com.aktie.feira.presenters.dtos.response;

import java.time.LocalDateTime;

public record CreateCompanyResDTO(String id, String name, String document, LocalDateTime createdAt) {
}
