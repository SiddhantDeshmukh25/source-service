package com.citi.source.service.impl;

import com.citi.source.entity.InvestmentAsset;
import com.citi.source.model.EquitySource;
import com.citi.source.repository.AssetRepository;
import com.citi.source.service.EquityInitializer;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;

@Service
public class EquityInitializerImpl implements EquityInitializer {

    private final WebClient webClient;
    private final AssetRepository assetRepository;

    public EquityInitializerImpl(WebClient webClient, AssetRepository assetRepository) {
        this.webClient = webClient;
        this.assetRepository = assetRepository;
    }

    @Override
    public List<EquitySource> fetchFromRcp()
    {
        List<EquitySource> equitySourceList = webClient.get()
                .uri("/rcp-stories/equities")
                .retrieve()
                .bodyToFlux(EquitySource.class)
                .collectList()
                .block();
        return equitySourceList;
    }
    @Override
    public List<InvestmentAsset> fetchDataFromDb() {
        return assetRepository.findAll();
    }
}
