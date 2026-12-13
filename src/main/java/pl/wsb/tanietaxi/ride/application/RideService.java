package pl.wsb.tanietaxi.ride.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.tanietaxi.account.domain.UserAccount;
import pl.wsb.tanietaxi.account.repository.UserAccountRepository;
import pl.wsb.tanietaxi.pricing.entity.Tariff;
import pl.wsb.tanietaxi.pricing.repository.TariffRepository;
import pl.wsb.tanietaxi.ride.dto.NewRideRequestDTO;
import pl.wsb.tanietaxi.ride.dto.RideResponseDTO;
import pl.wsb.tanietaxi.ride.entity.Ride;
import pl.wsb.tanietaxi.ride.entity.Route;
import pl.wsb.tanietaxi.ride.repository.RideRepository;
import pl.wsb.tanietaxi.shared.NotFoundException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RideService {

    private final RideRepository rides;
    private final TariffRepository tariffs;
    private final UserAccountRepository accounts;

    public RideService(RideRepository rides, TariffRepository tariffs, UserAccountRepository accounts) {
        this.rides = rides;
        this.tariffs = tariffs;
        this.accounts = accounts;
    }

    public List<RideResponseDTO> all() {
        return rides.findAll().stream().map(RideResponseDTO::from).toList();
    }

    @Transactional
    public RideResponseDTO order(NewRideRequestDTO request) {
        UserAccount passenger = accounts.findById(request.passengerId())
                .orElseThrow(() -> new NotFoundException("Nie ma konta o id " + request.passengerId()));
        Tariff tariff = tariffs.findById(request.tariffId())
                .orElseThrow(() -> new NotFoundException("Nie ma cennika o id " + request.tariffId()));
        BigDecimal price = tariff.getBaseFare()
                .add(tariff.getPricePerKm().multiply(request.distanceKm()))
                .setScale(2, RoundingMode.HALF_UP);
        Route route = new Route(request.pickupAddress(), request.destinationAddress(), request.distanceKm());
        return RideResponseDTO.from(rides.save(new Ride(passenger, tariff, route, price)));
    }
}
