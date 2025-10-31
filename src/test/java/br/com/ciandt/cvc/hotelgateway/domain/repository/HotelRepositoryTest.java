package br.com.ciandt.cvc.hotelgateway.domain.repository;

import static org.assertj.core.api.Assertions.assertThat;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;

@QuarkusTest
class HotelRepositoryTest {

    @Inject
    HotelRepository hotelRepository;

    @Test
    void shouldPersistHotelInMongoDB() {
        // Given
        Hotel hotel = new Hotel("Hotel Test", "Rio de Janeiro", "Brasil", 5);

        // When
        hotelRepository.persist(hotel);

        // Then
        assertThat(hotel.id).isNotNull();

        Hotel foundHotel = hotelRepository.findById(hotel.id);
        assertThat(foundHotel).isNotNull();
        assertThat(foundHotel.name).isEqualTo("Hotel Test");
        assertThat(foundHotel.city).isEqualTo("Rio de Janeiro");
    }

    @Test
    void shouldFindHotelsByCity() {
        // Given
        Hotel h1 = new Hotel("Hotel SP 1", "São Paulo", "Brasil", 4);
        Hotel h2 = new Hotel("Hotel SP 2", "São Paulo", "Brasil", 3);
        Hotel h3 = new Hotel("Hotel RJ", "Rio de Janeiro", "Brasil", 5);
        hotelRepository.persist(h1);
        hotelRepository.persist(h2);
        hotelRepository.persist(h3);

        // When
        List<Hotel> hotelsInSP = hotelRepository.findByCity("São Paulo");

        // Then
        assertThat(hotelsInSP).hasSize(2).allMatch(h -> h.city.equals("São Paulo"));
    }

    @Test
    void shouldPersistHotelWithRooms() {
        // Given
        Hotel hotel = new Hotel("Hotel Quarto", "Curitiba", "Brasil", 4);
        hotel.rooms.add(new Room("DELUXE", BigDecimal.valueOf(250), 2));
        hotel.rooms.add(new Room("SUITE", BigDecimal.valueOf(400), 4));

        // When
        hotelRepository.persist(hotel);

        // Then
        Hotel found = hotelRepository.findById(hotel.id);
        assertThat(found.rooms).hasSize(2);
        assertThat(found.rooms.get(0).type).isEqualTo("DELUXE");
    }
}
