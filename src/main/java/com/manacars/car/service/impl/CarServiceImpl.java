
package com.manacars.car.service.impl;

import com.manacars.brand.entity.Brand;
import com.manacars.brand.repository.BrandRepository;

import com.manacars.location.entity.LocationType;
import com.manacars.model.entity.CarModel;
import com.manacars.model.repository.CarModelRepository;

import com.manacars.location.entity.Location;
import com.manacars.location.repository.LocationRepository;

import com.manacars.car.dto.CarRequest;
import com.manacars.car.dto.CarResponse;
import com.manacars.car.entity.*;
import com.manacars.car.mapper.CarMapper;
import com.manacars.car.repository.CarRepository;
import com.manacars.car.service.CarService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;

@Service
@Transactional
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final BrandRepository brandRepository;
    private final CarModelRepository carModelRepository;
    private final LocationRepository locationRepository;
    private final CarMapper carMapper;

    public CarServiceImpl(
            CarRepository carRepository,
            BrandRepository brandRepository,
            CarModelRepository carModelRepository,
            LocationRepository locationRepository,
            CarMapper carMapper) {

        this.carRepository = carRepository;
        this.brandRepository = brandRepository;
        this.carModelRepository = carModelRepository;
        this.locationRepository = locationRepository;
        this.carMapper = carMapper;
    }

    @Override
    public CarResponse createCar(CarRequest request) {

        Brand brand = brandRepository.findById(request.getBrandId())
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        CarModel model = carModelRepository.findById(request.getModelId())
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() -> new RuntimeException("Model not found"));

        if (!model.getBrand().getId().equals(brand.getId())) {
            throw new RuntimeException(
                    "Selected model does not belong to selected brand");
        }

        Location location = locationRepository.findById(request.getLocationId())
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() -> new RuntimeException("Location not found"));

        if (location.getType() != LocationType.MANDAL) {
            throw new RuntimeException(
                    "Please select a town as the car listing location");
        }

        validateCarYear(request);

        Car car = new Car();

        car.setBrand(brand);
        car.setModel(model);
        car.setManufacturingYear(request.getManufacturingYear());
        car.setRegistrationYear(request.getRegistrationYear());
        car.setFuelType(request.getFuelType());
        car.setTransmissionType(request.getTransmissionType());
        car.setBodyType(request.getBodyType());
        car.setKmsDriven(request.getKmsDriven());
        car.setOwnershipType(request.getOwnershipType());
        car.setPrice(request.getPrice());
        car.setDescription(request.getDescription());
        car.setLocation(location);
        car.setSellerId(request.getSellerId());

        car.setListingStatus(ListingStatus.PENDING_APPROVAL);

        return carMapper.toResponse(carRepository.save(car));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarResponse> getApprovedCars() {

        return carRepository
                .findByListingStatusOrderByCreatedAtDesc(
                        ListingStatus.APPROVED)
                .stream()
                .map(carMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CarResponse getCarById(Long id) {

        Car car = carRepository.findById(id)
                .filter(item ->
                        item.getListingStatus() == ListingStatus.APPROVED)
                .orElseThrow(() ->
                        new RuntimeException("Approved car not found"));

        return carMapper.toResponse(car);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarResponse> getCarsBySeller(Long sellerId) {

        return carRepository.findBySellerIdOrderByCreatedAtDesc(sellerId)
                .stream()
                .map(carMapper::toResponse)
                .toList();
    }

    @Override
    public CarResponse updateCar(Long id, CarRequest request) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (car.getListingStatus() == ListingStatus.SOLD ||
                car.getListingStatus() == ListingStatus.INACTIVE) {
            throw new RuntimeException("This listing cannot be updated");
        }

        Brand brand = brandRepository.findById(request.getBrandId())
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        CarModel model = carModelRepository.findById(request.getModelId())
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() -> new RuntimeException("Model not found"));

        if (!model.getBrand().getId().equals(brand.getId())) {
            throw new RuntimeException(
                    "Selected model does not belong to selected brand");
        }

        Location location = locationRepository.findById(request.getLocationId())
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() -> new RuntimeException("Location not found"));

        if (location.getType() != com.manacars.location.entity.LocationType.TOWN) {
            throw new RuntimeException("Please select a town");
        }

        validateCarYear(request);

        car.setBrand(brand);
        car.setModel(model);
        car.setManufacturingYear(request.getManufacturingYear());
        car.setRegistrationYear(request.getRegistrationYear());
        car.setFuelType(request.getFuelType());
        car.setTransmissionType(request.getTransmissionType());
        car.setBodyType(request.getBodyType());
        car.setKmsDriven(request.getKmsDriven());
        car.setOwnershipType(request.getOwnershipType());
        car.setPrice(request.getPrice());
        car.setDescription(request.getDescription());
        car.setLocation(location);

        // A modified listing must be reviewed again.
        car.setListingStatus(ListingStatus.PENDING_APPROVAL);

        return carMapper.toResponse(carRepository.save(car));
    }

    @Override
    public void deactivateCar(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        car.setListingStatus(ListingStatus.INACTIVE);

        carRepository.save(car);
    }

    private void validateCarYear(CarRequest request) {

        int currentYear = Year.now().getValue();

        if (request.getManufacturingYear() > currentYear) {
            throw new RuntimeException(
                    "Manufacturing year cannot be in the future");
        }

        if (request.getRegistrationYear() != null &&
                (request.getRegistrationYear() < request.getManufacturingYear()
                        || request.getRegistrationYear() > currentYear)) {
            throw new RuntimeException("Invalid registration year");
        }
    }
}
