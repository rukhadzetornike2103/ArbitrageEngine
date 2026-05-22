package com.code.arbitageengine.arbitageengine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // we called restController so this class has access to the web
public class MarketController {
    @Autowired
    private ExchangeRepository rate;//passed ExchangeRepository as a private variable
    //now the main goal is to catch an entire list at once
    @Autowired
    private ArbitrageService arbitrageService;
    @GetMapping("/check-arbitrage")
    public String checkMarket(){
        return arbitrageService.detectArbitrage();
    }
    @PostMapping("/load-market")
    public List<ExchangeRate> loadMarketData(@RequestBody List<ExchangeRate> incomingRates){
        //so we are going to POST whatever is inside this method and the body of this is a list derived from ExchangeRate
        //so it is going to be a list that contains the variables derived from the class Exchange rate

        if(incomingRates != null && !incomingRates.isEmpty()){
            rate.saveAll(incomingRates);
        }else{

            incomingRates = incomingRates;
        }
        return incomingRates;
    }
}
