package br.com.ciandt.cvc.hotelgateway.util;

import java.math.BigDecimal;
import br.com.ciandt.cvc.hotelgateway.domain.model.Room;

public class RoomBuilder {

    private String type = "STANDARD";
    private BigDecimal dailyRate = BigDecimal.valueOf(100);
    private Integer maxOccupancy = 2;

    public static RoomBuilder builder() {
        return new RoomBuilder();
    }

    public RoomBuilder withType(String type) {
        this.type = type;
        return this;
    }

    public RoomBuilder withDailyRate(BigDecimal rate) {
        this.dailyRate = rate;
        return this;
    }

    public RoomBuilder withMaxOccupancy(Integer occupancy) {
        this.maxOccupancy = occupancy;
        return this;
    }

    public Room build() {
        return new Room(type, dailyRate, maxOccupancy);
    }
}
