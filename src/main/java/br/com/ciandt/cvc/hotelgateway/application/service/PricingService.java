package br.com.ciandt.cvc.hotelgateway.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PricingService {

    public BigDecimal calculateTotal(Room room, LocalDate checkIn, LocalDate checkOut) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        return room.dailyRate.multiply(BigDecimal.valueOf(nights));
    }
}
