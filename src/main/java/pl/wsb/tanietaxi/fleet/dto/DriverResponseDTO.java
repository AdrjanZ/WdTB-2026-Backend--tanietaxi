package pl.wsb.tanietaxi.fleet.dto;

import pl.wsb.tanietaxi.fleet.entity.Driver;

import java.math.BigDecimal;

public record DriverResponseDTO(Long id, String fullName, String phone, BigDecimal rating, Boolean active) {

    public static DriverResponseDTO from(Driver d) {
        return new DriverResponseDTO(d.getId(), d.getFullName(), d.getPhone(), d.getRating(), d.getActive());
    }
}
