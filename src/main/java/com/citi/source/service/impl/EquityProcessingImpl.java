package com.citi.source.service.impl;

import com.citi.source.entity.InvestmentAsset;
import com.citi.source.model.EquitySource;
import com.citi.source.service.EquityProcessing;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquityProcessingImpl implements EquityProcessing {

    @Override
    public void sync(List<EquitySource> rcpData, List<InvestmentAsset> dbData) {
        for (EquitySource equitySource : rcpData) {
            String isin = equitySource.getIsin();
            dbData
        }
    }
}

