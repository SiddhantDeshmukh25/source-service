package com.citi.source.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.engine.internal.Cascade;

import java.math.BigDecimal;

@Entity
@Data
public class Equity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  // Primary key
    private String exchangeCode;

    private String series;

    private BigDecimal faceValue;

    private String sector;

    private String industry;

    @ManyToOne(cascade = CascadeType.ALL)
    InvestmentAsset investmentAsset;

}