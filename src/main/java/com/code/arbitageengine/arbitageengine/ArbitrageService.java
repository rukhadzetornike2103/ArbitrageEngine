package com.code.arbitageengine.arbitageengine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service//now we slap the service on this, this is going to hold the heavy logic now and will seperate from controllers
public class ArbitrageService {
    @Autowired
    private ExchangeRepository repository;
    public String detectArbitrage(){
        List<ExchangeRate> marketData = repository.findAll();
        //the findAll is springboot magic which retrieves a SQL list
        if(marketData.isEmpty()){
            return "It's empty";
        }
        Set<String> currencies = new HashSet<>();

        for(ExchangeRate m : marketData){
            currencies.add(m.getBaseCurrency());
            currencies.add(m.getTargetCurrency());
            //we are adding the baseCurrency and targetCurrency to the currencies set
        }

        Map<String, Double> distances = new HashMap<>();

        for(String c : currencies){
            distances.put(c, 0.0);
        }
        //alright, now it's time for the heavy logic
        for(int i =0; i <= currencies.size() - 1; i++){
            for(ExchangeRate edge : marketData){
                String baseCurrency = edge.getBaseCurrency();
                String targetCurrency = edge.getTargetCurrency();
                double weight = -Math.log(edge.getRate());
                //so we are extracting all rates of each component of the exchangeRate List
                if(distances.get(baseCurrency) + weight < distances.get(targetCurrency)){
                    //we are checking if baseCurrency with weight is less than the target currency
                    //if it is
                    distances.put(targetCurrency, distances.get(baseCurrency) + weight);
                }
            }
        }
        for(ExchangeRate m : marketData){//so we are double checking, if the results are the same and it keeps getting smaller we get a money loophole
            double weight = -Math.log(m.getRate());
            String base = m.getBaseCurrency();
            String target = m.getTargetCurrency();
            if(distances.get(base) + weight < distances.get(target)){
                return "Arbitrage found! Print Money: ";
            }
        }



        return "Market is stable, no arbitrage found!";
    }
}
