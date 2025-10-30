package br.com.ciandt.cvc.hotelgateway.application.service;

import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.repository.HotelRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class HotelService {

    @Inject
    HotelRepository hotelRepository;

    public Hotel createHotel(String name, String city, String country, Integer rating) {
        Hotel hotel = new Hotel(name, city, country, rating);
        hotelRepository.persist(hotel);
        return hotel;
    }
}
