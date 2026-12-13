package pl.wsb.tanietaxi.ride.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record NewRideRequestDTO(
        @NotNull Long passengerId,
        @NotNull Long tariffId,
        @NotBlank @Size(max = 120) String pickupAddress,
        @NotBlank @Size(max = 120) String destinationAddress,
        @NotNull @Positive @Digits(integer = 4, fraction = 2) BigDecimal distanceKm) {
}
