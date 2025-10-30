package br.com.ciandt.cvc.hotelgateway.application.service;

import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;
import br.com.ciandt.cvc.hotelgateway.domain.repository.HotelRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.bson.types.ObjectId;

@ApplicationScoped
public class HotelService {
    @Inject
    HotelRepository hotelRepository;

    public Hotel createHotel(String name, String city, String country, Integer rating) {
        Hotel hotel = new Hotel();
        hotel.name = name;
        hotel.city = city;
        hotel.country = country;
        hotel.rating = rating;
        hotelRepository.persist(hotel);
        return hotel;
    }

    public Room addRoom(String hotelId, Room room) {
        Hotel hotel = hotelRepository.findById(new ObjectId(hotelId));
        hotel.rooms.add(room);
        hotelRepository.update(hotel);
        return room;
    }
}
