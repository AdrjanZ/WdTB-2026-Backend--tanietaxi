package pl.wsb.tanietaxi.fleet.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.tanietaxi.fleet.dto.VehicleResponseDTO;
import pl.wsb.tanietaxi.fleet.dto.VehicleCreateDTO;
import pl.wsb.tanietaxi.fleet.entity.Vehicle;
import pl.wsb.tanietaxi.fleet.repository.VehicleRepository;
import pl.wsb.tanietaxi.pricing.entity.VehicleClass;
import pl.wsb.tanietaxi.shared.NotFoundException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class VehicleService {

    private final VehicleRepository vehicles;

    public VehicleService(VehicleRepository vehicles) {
        this.vehicles = vehicles;
    }

    public List<VehicleResponseDTO> search(VehicleClass vehicleClass) {
        return vehicles.findByVehicleClass(vehicleClass).stream().map(VehicleResponseDTO::from).toList();
    }

    @Transactional
    public VehicleResponseDTO create(VehicleCreateDTO request) {
        Vehicle vehicle = new Vehicle(request.brand(), request.model(), request.registrationNumber(),
                request.seats(), request.vehicleClass());
        return VehicleResponseDTO.from(vehicles.save(vehicle));
    }

    @Transactional
    public VehicleResponseDTO setActive(Long id, boolean active) {
        Vehicle vehicle = vehicles.findById(id)
                .orElseThrow(() -> new NotFoundException("Nie ma auta o id " + id));
        vehicle.setActive(active);
        return VehicleResponseDTO.from(vehicle);
    }
}
