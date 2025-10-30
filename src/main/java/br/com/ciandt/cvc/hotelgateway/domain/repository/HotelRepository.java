package br.com.ciandt.cvc.hotelgateway.domain.repository;

import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class HotelRepository implements PanacheMongoRepository<Hotel> {
    public List<Hotel> findByCity(String city) {
        return find("city", city).list();
    }
}
