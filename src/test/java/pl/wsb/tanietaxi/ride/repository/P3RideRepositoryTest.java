package pl.wsb.tanietaxi.ride.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3RideRepositoryTest {

    @Autowired
    private RideRepository rides;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ile przejazdów wykonał każdy kierowca i jaki przyniosły łączny przychód? Od największego przychodu.")
    void p3RevenueByDriver() {
        List<DriverRevenue> rows = rides.revenueByDriver();

        assertThat(rows).extracting(DriverRevenue::getDriverName, DriverRevenue::getRides, DriverRevenue::getRevenue)
                .containsExactly(
                        tuple("Ewa Kowalczyk", 1L, new BigDecimal("44.80")),
                        tuple("Tomasz Nowak", 2L, new BigDecimal("32.88")),
                        tuple("Marta Zielińska", 1L, new BigDecimal("13.44")));
    }
}
