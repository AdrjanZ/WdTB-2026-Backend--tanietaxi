package pl.wsb.tanietaxi.fleet.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pl.wsb.tanietaxi.pricing.entity.VehicleClass;

public record VehicleCreateDTO(
        @NotBlank @Size(max = 40) String brand,
        @NotBlank @Size(max = 60) String model,
        @NotBlank @Size(max = 20) String registrationNumber,
        @NotNull @Min(1) Integer seats,
        @NotNull VehicleClass vehicleClass) {
}
