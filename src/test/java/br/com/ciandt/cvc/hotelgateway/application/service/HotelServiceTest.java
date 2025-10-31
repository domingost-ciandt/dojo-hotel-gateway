package br.com.ciandt.cvc.hotelgateway.application.service;

import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import java.math.BigDecimal;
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

    @Test
    void shouldAddRoomToHotel() {
        // Given
        Hotel hotel = hotelService.createHotel("Hotel Central", "São Paulo", "Brasil", 4);
        Room room = new Room("STANDARD", BigDecimal.valueOf(150.00), 2);

        // When
        Room addedRoom = hotelService.addRoom(hotel.id.toHexString(), room);

        // Then
        assertThat(addedRoom).isNotNull();
        assertThat(addedRoom.type).isEqualTo("STANDARD");
        assertThat(addedRoom.dailyRate).isEqualByComparingTo(BigDecimal.valueOf(150.00));
        assertThat(addedRoom.maxOccupancy).isEqualTo(2);
    }
}
