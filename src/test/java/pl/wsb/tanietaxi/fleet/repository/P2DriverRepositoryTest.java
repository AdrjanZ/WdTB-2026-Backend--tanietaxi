package pl.wsb.tanietaxi.fleet.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.tanietaxi.fleet.entity.Driver;
import pl.wsb.tanietaxi.ride.entity.RideStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2DriverRepositoryTest {

    @Autowired
    private DriverRepository drivers;

    @Test
    @DisplayName("P2 Którzy kierowcy mają co najmniej jeden przejazd o podanym statusie? Każdy kierowca tylko raz.")
    void p2DriversWithRideStatus() {
        List<Driver> found = drivers.withRideStatus(RideStatus.COMPLETED);

        assertThat(found).extracting(Driver::getFullName)
                .containsExactlyInAnyOrder("Tomasz Nowak", "Ewa Kowalczyk");
    }
}
