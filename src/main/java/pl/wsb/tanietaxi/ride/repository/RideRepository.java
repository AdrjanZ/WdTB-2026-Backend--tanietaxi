package pl.wsb.tanietaxi.ride.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.tanietaxi.ride.entity.Ride;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {

    List<Ride> findByDriver_FullName(String fullName);

    List<Ride> findByTariff_NameOrderByOrderedAtDesc(String tariffName);

    @Query("""
            select d.fullName as driverName, count(r) as rides, sum(r.price) as revenue
            from Ride r join r.driver d
            group by d.fullName
            order by sum(r.price) desc
            """)
    List<DriverRevenue> revenueByDriver();
}
