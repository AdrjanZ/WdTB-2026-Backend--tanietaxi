package pl.wsb.tanietaxi.fleet.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import pl.wsb.tanietaxi.fleet.dto.VehicleCreateDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.tanietaxi.fleet.application.VehicleService;
import pl.wsb.tanietaxi.fleet.dto.VehicleResponseDTO;
import pl.wsb.tanietaxi.pricing.entity.VehicleClass;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponseDTO create(@Valid @RequestBody VehicleCreateDTO request) {
        return service.create(request);
    }

    @GetMapping("/search")
    public List<VehicleResponseDTO> search(@RequestParam VehicleClass vehicleClass) {
        return service.search(vehicleClass);
    }

    @PatchMapping("/{id}/active")
    public VehicleResponseDTO setActive(@PathVariable Long id, @RequestParam boolean active) {
        return service.setActive(id, active);
    }
}
