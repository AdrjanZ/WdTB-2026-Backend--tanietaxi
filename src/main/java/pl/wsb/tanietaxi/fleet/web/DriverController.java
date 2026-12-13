package pl.wsb.tanietaxi.fleet.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.tanietaxi.fleet.application.DriverService;
import pl.wsb.tanietaxi.fleet.dto.DriverResponseDTO;
import pl.wsb.tanietaxi.fleet.dto.DriverRevenueDTO;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService service;

    public DriverController(DriverService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public DriverResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/revenue")
    public List<DriverRevenueDTO> revenue() {
        return service.revenue();
    }
}
