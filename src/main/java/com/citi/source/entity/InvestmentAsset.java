package com.citi.source.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class InvestmentAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    String symbol;

    String name;

    String identifier;

    @ManyToOne
    InstrumentType instrumentType;

    @OneToMany(mappedBy = "investmentAsset", cascade = CascadeType.ALL)
    List<Equity> equityList= new ArrayList<>();

    @OneToMany(mappedBy = "investmentAsset",cascade = CascadeType.ALL)
    List<Bond> bondList= new ArrayList<>();

    @OneToMany(mappedBy = "investmentAsset",cascade = CascadeType.ALL)
    List<AssetAdditionalData>  assetAdditionalDataList= new ArrayList<>();
}