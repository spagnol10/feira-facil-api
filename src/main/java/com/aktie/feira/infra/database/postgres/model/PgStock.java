package com.aktie.feira.infra.database.postgres.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_STOCK")
public class PgStock extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne()
    private PgCompany company;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PgCompany getCompany() {
        return company;
    }

    public void setCompany(PgCompany company) {
        this.company = company;
    }

}
