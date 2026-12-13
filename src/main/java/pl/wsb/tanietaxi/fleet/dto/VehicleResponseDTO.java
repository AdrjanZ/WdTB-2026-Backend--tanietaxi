package pl.wsb.tanietaxi.fleet.dto;

import pl.wsb.tanietaxi.fleet.entity.Vehicle;
import pl.wsb.tanietaxi.pricing.entity.VehicleClass;

public record VehicleResponseDTO(Long id, String brand, String model, String registrationNumber,
                                 Integer seats, VehicleClass vehicleClass, Boolean active) {

    public static VehicleResponseDTO from(Vehicle v) {
        return new VehicleResponseDTO(v.getId(), v.getBrand(), v.getModel(), v.getRegistrationNumber(),
                v.getSeats(), v.getVehicleClass(), v.getActive());
    }
}
