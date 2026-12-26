package com.citi.source.service;

import com.citi.source.model.EquitySource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class EquitySchedulerImpl implements EquityScheduler{

    private final WebClient webClient;

    public EquitySchedulerImpl(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public String equitySync() {

        List<EquitySource> equitySourceList = webClient.get()
                .uri("/rcp-stories/equities")
                .retrieve()
                .bodyToFlux(EquitySource.class)
                .collectList()
                .block();

        return "success";
    }

}
