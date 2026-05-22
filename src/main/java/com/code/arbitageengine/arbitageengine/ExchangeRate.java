package com.code.arbitageengine.arbitageengine;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ExchangeRate {
    @Id//this is the id annotation slapped on to tell spring this variable is for ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)//this counts the rows automatically
    private Long id;
    private String baseCurrency, targetCurrency;
    private double rate;

    public ExchangeRate(){

    }//emtpy constructor

    public double getRate() {
        return rate;
    }

    public Long getId() {
        return id;
    }

    public String getBaseCurrency() {
        return baseCurrency;
    }

    public String getTargetCurrency() {
        return targetCurrency;
    }

    public void setBaseCurrency(String baseCurrency) {
        this.baseCurrency = baseCurrency;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public void setTargetCurrency(String targetCurrency) {
        this.targetCurrency = targetCurrency;
    }
}
