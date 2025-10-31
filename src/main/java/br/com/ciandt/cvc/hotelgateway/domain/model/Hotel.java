package br.com.ciandt.cvc.hotelgateway.domain.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import java.util.ArrayList;
import java.util.List;

@MongoEntity(collection = "hotels")
public class Hotel extends PanacheMongoEntity {
    public String name;
    public String city;
    public String country;
    public Integer rating;
    public List<Room> rooms = new ArrayList<>();

    public Hotel() {
    }

    public Hotel(String name, String city, String country, Integer rating) {
        this.name = name;
        this.city = city;
        this.country = country;
        this.rating = rating;
    }
}
