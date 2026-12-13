package pl.wsb.tanietaxi.fleet.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.tanietaxi.fleet.dto.DriverResponseDTO;
import pl.wsb.tanietaxi.fleet.dto.DriverRevenueDTO;
import pl.wsb.tanietaxi.fleet.repository.DriverRepository;
import pl.wsb.tanietaxi.ride.repository.RideRepository;
import pl.wsb.tanietaxi.shared.NotFoundException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DriverService {

    private final DriverRepository drivers;
    private final RideRepository rides;

    public DriverService(DriverRepository drivers, RideRepository rides) {
        this.drivers = drivers;
        this.rides = rides;
    }

    public DriverResponseDTO byId(Long id) {
        return DriverResponseDTO.from(drivers.findById(id)
                .orElseThrow(() -> new NotFoundException("Nie ma kierowcy o id " + id)));
    }

    public List<DriverRevenueDTO> revenue() {
        return rides.revenueByDriver().stream().map(DriverRevenueDTO::from).toList();
    }
}
