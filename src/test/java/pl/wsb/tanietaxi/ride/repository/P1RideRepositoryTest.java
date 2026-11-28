package pl.wsb.tanietaxi.ride.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.tanietaxi.ride.entity.Ride;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1RideRepositoryTest {

    @Autowired
    private RideRepository rides;

    @Test
    @DisplayName("P1 Jakie przejazdy rozliczono według taryfy o podanej nazwie? Od najpóźniej zamówionego.")
    void p1RidesOfTariff() {
        List<Ride> found = rides.findByTariff_NameOrderByOrderedAtDesc("Ekonomiczny dzienny");

        assertThat(found).extracting(r -> r.getRoute().getPickupAddress())
                .containsExactly("Rynek 1, Wrocław", "ul. Ruska 46, Wrocław", "pl. Grunwaldzki 1, Wrocław");
    }
}
