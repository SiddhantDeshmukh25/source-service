package com.citi.source.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class InstrumentType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String name;
    String code;

    @OneToMany(mappedBy = "instrumentType")
    private List<InvestmentAsset> investment_asset;
}
