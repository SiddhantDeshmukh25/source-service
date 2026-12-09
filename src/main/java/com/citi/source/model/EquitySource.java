package com.citi.source.model;

import lombok.Data;

@Data
public class EquitySource {


    private String securityName;
    private String symbol;
    private String isin;
    private String exchangeCode;
    private String series;
}
