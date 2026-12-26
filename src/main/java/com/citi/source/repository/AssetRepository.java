package com.citi.source.repository;

import com.citi.source.entity.InvestmentAsset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<InvestmentAsset, Integer> {

    boolean existsByIdentifier(String identifier);
}
