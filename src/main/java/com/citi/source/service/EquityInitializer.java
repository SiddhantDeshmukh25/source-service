package com.citi.source.service;

import com.citi.source.entity.InvestmentAsset;
import com.citi.source.model.EquitySource;

import java.util.List;

public interface EquityInitializer {
    List<EquitySource> fetchFromRcp();
    List<InvestmentAsset> fetchDataFromDb();
}
