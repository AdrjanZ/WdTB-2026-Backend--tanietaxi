package pl.wsb.tanietaxi.ride.dto;

import pl.wsb.tanietaxi.ride.entity.Ride;
import pl.wsb.tanietaxi.ride.entity.RideStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RideResponseDTO(Long id, String passenger, String tariff, String driver,
                              String pickupAddress, String destinationAddress, BigDecimal distanceKm,
                              BigDecimal price, RideStatus status, LocalDateTime orderedAt) {

    public static RideResponseDTO from(Ride r) {
        return new RideResponseDTO(r.getId(), r.getPassenger().getDisplayName(), r.getTariff().getName(),
                r.getDriver() == null ? null : r.getDriver().getFullName(),
                r.getRoute().getPickupAddress(), r.getRoute().getDestinationAddress(), r.getRoute().getDistanceKm(),
                r.getPrice(), r.getStatus(), r.getOrderedAt());
    }
}
