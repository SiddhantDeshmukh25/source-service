package com.citi.source.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Bond {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  // Primary key

    private String bondType;

    private Boolean liquid;

    private String issuerIdentifier;

    private String recommendation;

    @ManyToOne
    InvestmentAsset investmentAsset;
}
