package pl.wsb.tanietaxi.fleet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.tanietaxi.fleet.entity.Driver;
import pl.wsb.tanietaxi.ride.entity.RideStatus;

import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    @Query("""
            select distinct d
            from Ride r join r.driver d
            where r.status = :status
            """)
    List<Driver> withRideStatus(@Param("status") RideStatus status);
}
