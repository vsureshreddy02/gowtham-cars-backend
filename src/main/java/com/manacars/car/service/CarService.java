
package com.manacars.car.service;

import com.manacars.car.dto.CarRequest;
import com.manacars.car.dto.CarResponse;

import java.util.List;

public interface CarService {

    // Create a new car listing
    CarResponse createCar(CarRequest request);

    // Public: Get approved cars
    List<CarResponse> getApprovedCars();

    // Public: Get approved car details
    CarResponse getCarById(Long id);

    // Seller: Get seller listings
    List<CarResponse> getCarsBySeller(Long sellerId);

    // Update a car listing
    CarResponse updateCar(Long id, CarRequest request);

    // Admin: Get all car listings
    List<CarResponse> getAllCarsForAdmin();

    // Admin: Get pending approval listings
    List<CarResponse> getPendingApprovalCars();

    // Admin: Approve a listing
    CarResponse approveCar(Long id);

    // Admin: Reject a listing
    CarResponse rejectCar(Long id);

    // Mark an approved listing as sold
    CarResponse markCarAsSold(Long id);

    // Deactivate a listing
    void deactivateCar(Long id);
}
