package br.com.ciandt.cvc.hotelgateway.application.service;

import java.util.List;
import br.com.ciandt.cvc.hotelgateway.application.dto.SearchRequest;
import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.repository.HotelRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GatewayService {

    @Inject
    HotelRepository hotelRepository;

    public List<Hotel> search(SearchRequest request) {
        return hotelRepository.findByCity(request.city).stream().filter(
                hotel -> hotel.rooms.stream().anyMatch(room -> room.maxOccupancy >= request.guests))
                .toList();
    }
}
