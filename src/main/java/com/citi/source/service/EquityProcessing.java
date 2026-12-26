package com.citi.source.service;

import com.citi.source.entity.InvestmentAsset;
import com.citi.source.model.EquitySource;

import java.util.List;

public interface EquityProcessing {

      void sync(List<EquitySource> rcpData, List<InvestmentAsset> dbData);

}