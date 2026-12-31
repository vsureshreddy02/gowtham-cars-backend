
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

    // Create a new car listing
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

        // Every new listing requires admin approval
        car.setListingStatus(ListingStatus.PENDING_APPROVAL);

        return carMapper.toResponse(carRepository.save(car));
    }

    // Public: Get only approved cars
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

    // Public: Get approved car details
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

    // Seller: Get listings belonging to a seller
    @Override
    @Transactional(readOnly = true)
    public List<CarResponse> getCarsBySeller(Long sellerId) {

        return carRepository.findBySellerIdOrderByCreatedAtDesc(sellerId)
                .stream()
                .map(carMapper::toResponse)
                .toList();
    }

    // Update an existing listing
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

        if (location.getType() != LocationType.MANDAL) {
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

        // Modified listing must be reviewed again
        car.setListingStatus(ListingStatus.PENDING_APPROVAL);

        return carMapper.toResponse(carRepository.save(car));
    }

    // Admin: Get all listings regardless of status
    @Transactional(readOnly = true)
    public List<CarResponse> getAllCarsForAdmin() {

        return carRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(carMapper::toResponse)
                .toList();
    }

    // Admin: Get only pending approval listings
    @Transactional(readOnly = true)
    public List<CarResponse> getPendingApprovalCars() {

        return carRepository
                .findByListingStatusOrderByCreatedAtDesc(
                        ListingStatus.PENDING_APPROVAL)
                .stream()
                .map(carMapper::toResponse)
                .toList();
    }

    // Admin: Approve a pending listing
    public CarResponse approveCar(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (car.getListingStatus() != ListingStatus.PENDING_APPROVAL) {
            throw new RuntimeException(
                    "Only pending listings can be approved");
        }

        car.setListingStatus(ListingStatus.APPROVED);

        return carMapper.toResponse(carRepository.save(car));
    }

    // Admin: Reject a pending listing
    public CarResponse rejectCar(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (car.getListingStatus() != ListingStatus.PENDING_APPROVAL) {
            throw new RuntimeException(
                    "Only pending listings can be rejected");
        }

        car.setListingStatus(ListingStatus.REJECTED);

        return carMapper.toResponse(carRepository.save(car));
    }

    // Mark an approved listing as sold
    public CarResponse markCarAsSold(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (car.getListingStatus() != ListingStatus.APPROVED) {
            throw new RuntimeException(
                    "Only approved listings can be marked as sold");
        }

        car.setListingStatus(ListingStatus.SOLD);

        return carMapper.toResponse(carRepository.save(car));
    }

    // Deactivate a listing
    public void deactivateCar(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        car.setListingStatus(ListingStatus.INACTIVE);

        carRepository.save(car);
    }

    // Validate manufacturing and registration years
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
