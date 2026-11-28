package pl.wsb.tanietaxi.pricing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.tanietaxi.pricing.entity.Tariff;

public interface TariffRepository extends JpaRepository<Tariff, Long> {
}
