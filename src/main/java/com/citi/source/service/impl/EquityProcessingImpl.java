package com.citi.source.service.impl;

import com.citi.source.entity.InvestmentAsset;
import com.citi.source.model.EquitySource;
import com.citi.source.repository.AssetRepository;
import com.citi.source.service.EquityProcessing;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EquityProcessingImpl implements EquityProcessing {

    private final AssetRepository assetRepository;

    public EquityProcessingImpl(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @Override
    public void sync(List<EquitySource> rcpData,
                     List<InvestmentAsset> dbData) {
        Map<String, List<InvestmentAsset>> isinMap = dbData.stream().collect(Collectors.groupingBy(asset -> asset.getSymbol()));
        create(rcpData, dbData);
        update(rcpData, isinMap);
        delete(rcpData, dbData);
    }

    private void create(List<EquitySource> rcpData, List<InvestmentAsset> dbData) {
        for (EquitySource equitySource : rcpData) {
            String isin = equitySource.getIsin();
            boolean exists = assetRepository.existsByIdentifier(isin);
            if (!exists) {
                InvestmentAsset investmentAsset = new InvestmentAsset();
                investmentAsset.setIdentifier(isin);
                investmentAsset.setSymbol(equitySource.getSymbol());
                investmentAsset.setName(equitySource.getSecurityName());

                assetRepository.save(investmentAsset);
            }
        }
    }

    private void update(List<EquitySource> rcpData, Map<String, List<InvestmentAsset>> isinMap) {
        for (EquitySource equitySource : rcpData) {
            String isin = equitySource.getIsin();
            InvestmentAsset investmentAsset = isinMap.get(isin).stream().findFirst().orElse(null);
            if (investmentAsset != null) {
                investmentAsset.setSymbol(equitySource.getSymbol());
                investmentAsset.setName(equitySource.getSecurityName());
                assetRepository.save(investmentAsset);
            }
        }
    }

    private void delete(List<EquitySource> rcpData, List<InvestmentAsset> dbData) {
        for (InvestmentAsset investmentAsset : dbData) {
            boolean exists = false;
            for (EquitySource equitySource : rcpData) {
                if (investmentAsset.getIdentifier().equals(equitySource.getIsin())) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                assetRepository.delete(investmentAsset);
            }
        }
    }
}








 /* @Override
    public void sync(List<EquitySource> rcpData, List<InvestmentAsset> dbData) {
        for (EquitySource equitySource : rcpData) {
            String isin = equitySource.getIsin();
            String exchangeCode = equitySource.getExchangeCode();
            boolean exists = assetRepository.existsByIdentifier(isin);
            if(!exists) {
                InvestmentAsset investmentAsset = new InvestmentAsset();
                investmentAsset.setIdentifier(isin);
                investmentAsset.setSymbol(equitySource.getSymbol());
                investmentAsset.setName(equitySource.getSecurityName());
                assetRepository.save(investmentAsset);
            }
        }
    } */