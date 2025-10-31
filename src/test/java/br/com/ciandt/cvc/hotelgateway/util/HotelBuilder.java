package br.com.ciandt.cvc.hotelgateway.util;

import java.util.ArrayList;
import java.util.List;
import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;

public class HotelBuilder {

    private String name = "Hotel Default";
    private String city = "São Paulo";
    private String country = "Brasil";
    private Integer rating = 4;
    private List<Room> rooms = new ArrayList<>();

    public static HotelBuilder builder() {
        return new HotelBuilder();
    }

    public HotelBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public HotelBuilder withCity(String city) {
        this.city = city;
        return this;
    }

    public HotelBuilder withCountry(String country) {
        this.country = country;
        return this;
    }

    public HotelBuilder withRating(Integer rating) {
        this.rating = rating;
        return this;
    }

    public HotelBuilder withRoom(Room room) {
        this.rooms.add(room);
        return this;
    }

    public Hotel build() {
        Hotel hotel = new Hotel(name, city, country, rating);
        hotel.rooms = rooms;
        return hotel;
    }
}
