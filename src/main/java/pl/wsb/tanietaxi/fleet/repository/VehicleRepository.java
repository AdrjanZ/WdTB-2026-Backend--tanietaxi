package pl.wsb.tanietaxi.fleet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.tanietaxi.fleet.entity.Vehicle;
import pl.wsb.tanietaxi.pricing.entity.VehicleClass;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByVehicleClass(VehicleClass vehicleClass);
}
