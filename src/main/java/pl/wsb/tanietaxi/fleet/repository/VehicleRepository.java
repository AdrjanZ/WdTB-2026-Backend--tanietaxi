package pl.wsb.tanietaxi.fleet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.tanietaxi.fleet.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
