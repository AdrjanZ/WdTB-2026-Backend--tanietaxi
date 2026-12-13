package pl.wsb.tanietaxi.ride.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.tanietaxi.ride.application.RideService;
import pl.wsb.tanietaxi.ride.dto.NewRideRequestDTO;
import pl.wsb.tanietaxi.ride.dto.RideResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    private final RideService service;

    public RideController(RideService service) {
        this.service = service;
    }

    @GetMapping
    public List<RideResponseDTO> all() {
        return service.all();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RideResponseDTO order(@Valid @RequestBody NewRideRequestDTO request) {
        return service.order(request);
    }
}
