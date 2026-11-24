package com.citi.source.service;

import com.citi.source.entity.Equity;
import com.citi.source.entity.InvestmentAsset;

import java.util.List;

public class Demo {

    public void demo1(){
        InvestmentAsset investmentAsset = new InvestmentAsset();
        Equity equity = new Equity();
        investmentAsset.setEquityList(List.of(equity));
        //assetResposity.save(investmentAsset)
        Equity equity1 = new Equity();
        InvestmentAsset investmentAsset1 = new InvestmentAsset();
        equity1.setInvestmentAsset(investmentAsset1);
    }
}
