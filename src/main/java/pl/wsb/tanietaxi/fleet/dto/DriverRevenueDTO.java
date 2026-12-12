package pl.wsb.tanietaxi.fleet.dto;

import pl.wsb.tanietaxi.ride.repository.DriverRevenue;

import java.math.BigDecimal;

public record DriverRevenueDTO(String driverName, long rides, BigDecimal revenue) {

    public static DriverRevenueDTO from(DriverRevenue r) {
        return new DriverRevenueDTO(r.getDriverName(), r.getRides(), r.getRevenue());
    }
}
