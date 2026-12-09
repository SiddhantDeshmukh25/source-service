package com.citi.source.controller;

import com.citi.source.service.EquityScheduler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/test")
public class TestController {

    private final EquityScheduler equityScheduler;

    public TestController(EquityScheduler equityScheduler) {
        this.equityScheduler = equityScheduler;
    }

    @GetMapping("/rcp")
    public String callRcpService(){
        return equityScheduler.equitySync();
    }
}
