package pl.wsb.tanietaxi.ride.application;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import pl.wsb.tanietaxi.ride.dto.NewRideRequestDTO;
import pl.wsb.tanietaxi.ride.dto.RideResponseDTO;
import pl.wsb.tanietaxi.ride.entity.RideStatus;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(RideService.class)
class RideServiceTest {

    @Autowired
    private RideService service;

    @Test
    void orderPricesRideFromTariff() {
        RideResponseDTO ride = service.order(new NewRideRequestDTO(1L, 1L,
                "pl. Grunwaldzki 1, Wrocław", "ul. Fabryczna 29, Wrocław", new BigDecimal("6.20")));

        assertThat(ride.price()).isEqualByComparingTo("20.88");
        assertThat(ride.status()).isEqualTo(RideStatus.REQUESTED);
        assertThat(ride.passenger()).isEqualTo("Ola");
    }
}
