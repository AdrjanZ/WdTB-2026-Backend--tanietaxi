package pl.wsb.tanietaxi.ride.repository;

import java.math.BigDecimal;

public interface DriverRevenue {

    String getDriverName();

    long getRides();

    BigDecimal getRevenue();
}
