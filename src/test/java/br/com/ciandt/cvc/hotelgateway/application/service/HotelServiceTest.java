package br.com.ciandt.cvc.hotelgateway.application.service;

import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
@QuarkusTest
class HotelServiceTest {

    @Inject
    HotelService hotelService;

    @Test
    void shouldCreateHotelWithBasicInfo() {
        // Given
        String name = "Hotel Central";
        String city = "São Paulo";
        String country = "Brasil";
        Integer rating = 4;

        // When
        Hotel hotel = hotelService.createHotel(name, city, country, rating);

        // Then
        assertThat(hotel).isNotNull();
        assertThat(hotel.name).isEqualTo(name);
        assertThat(hotel.city).isEqualTo(city);
        assertThat(hotel.country).isEqualTo(country);
        assertThat(hotel.rating).isEqualTo(rating);
        assertThat(hotel.id).isNotNull();
    }
}
