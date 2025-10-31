package br.com.ciandt.cvc.hotelgateway.domain.model;

import java.math.BigDecimal;

public class Room {
    public String type;
    public BigDecimal dailyRate;
    public Integer maxOccupancy;

    public Room() {
    }

    public Room(String type, BigDecimal dailyRate, Integer maxOccupancy) {
        this.type = type;
        this.dailyRate = dailyRate;
        this.maxOccupancy = maxOccupancy;
    }
}
