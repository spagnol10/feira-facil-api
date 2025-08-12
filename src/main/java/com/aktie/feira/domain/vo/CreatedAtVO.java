package com.aktie.feira.domain.vo;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class CreatedAtVO {

    final LocalDateTime createdAt;

    public CreatedAtVO(final LocalDateTime createdAt) {
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public LocalDateTime getValue() {
        return createdAt;
    }

}