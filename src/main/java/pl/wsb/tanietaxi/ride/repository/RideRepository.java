package pl.wsb.tanietaxi.ride.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.tanietaxi.ride.entity.Ride;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {

    List<Ride> findByDriver_FullName(String fullName);
}
