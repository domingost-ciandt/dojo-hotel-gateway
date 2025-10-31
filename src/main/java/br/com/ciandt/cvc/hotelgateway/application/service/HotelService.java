package br.com.ciandt.cvc.hotelgateway.application.service;

import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;
import br.com.ciandt.cvc.hotelgateway.domain.repository.HotelRepository;
import org.bson.types.ObjectId;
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

    public Room addRoom(String hotelId, Room room) {
        Hotel hotel = hotelRepository.findById(new ObjectId(hotelId));
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel not found");
        }
        hotel.rooms.add(room);
        hotelRepository.update(hotel);
        return room;
    }
}
