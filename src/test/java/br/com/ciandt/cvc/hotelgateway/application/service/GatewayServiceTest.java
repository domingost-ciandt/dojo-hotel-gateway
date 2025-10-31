package br.com.ciandt.cvc.hotelgateway.application.service;

import static org.assertj.core.api.Assertions.assertThat;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import br.com.ciandt.cvc.hotelgateway.application.dto.SearchRequest;
import br.com.ciandt.cvc.hotelgateway.domain.model.Hotel;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;
import br.com.ciandt.cvc.hotelgateway.domain.repository.HotelRepository;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;

@QuarkusTest
class GatewayServiceTest {

    @Inject
    HotelRepository hotelRepository;

    @Inject
    GatewayService gatewayService;

    @Inject
    PricingService pricingService;

    @Test
    void shouldSearchHotelsInCity() {
        Hotel hotel = new Hotel("Hotel Central", "São Paulo", "Brasil", 4);
        hotel.rooms.add(new Room("STANDARD", BigDecimal.valueOf(150), 2));
        hotelRepository.persist(hotel);

        SearchRequest request = new SearchRequest("São Paulo",
            LocalDate.of(2024, 12, 15),
            LocalDate.of(2024, 12, 17),
            2);

        List<Hotel> result = gatewayService.search(request);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).city).isEqualTo("São Paulo");
        assertThat(result.get(0).rooms).isNotEmpty();
    }

    @Test
    void shouldCalculateTotalPriceForStay() {
        Room room = new Room("STANDARD", BigDecimal.valueOf(200), 2);
        LocalDate checkIn = LocalDate.of(2024, 12, 15);
        LocalDate checkOut = LocalDate.of(2024, 12, 17);

        BigDecimal total = pricingService.calculateTotal(room, checkIn, checkOut);

        assertThat(total).isEqualByComparingTo(BigDecimal.valueOf(400));
    }
}
