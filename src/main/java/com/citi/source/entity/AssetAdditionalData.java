package com.citi.source.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AssetAdditionalData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String securityToken;
    private String creditRating;
    private Boolean dividentFlag;
    @ManyToOne
    InvestmentAsset investmentAsset;
}

