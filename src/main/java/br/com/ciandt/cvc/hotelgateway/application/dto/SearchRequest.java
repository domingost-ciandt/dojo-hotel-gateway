package br.com.ciandt.cvc.hotelgateway.application.dto;

import java.time.LocalDate;

public class SearchRequest {
    public String city;
    public LocalDate checkIn;
    public LocalDate checkOut;
    public int guests;

    public SearchRequest() {}

    public SearchRequest(String city, LocalDate checkIn, LocalDate checkOut, int guests) {
        this.city = city;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.guests = guests;
    }
}
