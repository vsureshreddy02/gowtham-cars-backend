
package com.manacars.car.controller;

import com.manacars.common.response.ApiResponse;
import com.manacars.car.dto.CarRequest;
import com.manacars.car.dto.CarResponse;
import com.manacars.car.service.CarService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    // Create a new car listing
    @PostMapping
    public ResponseEntity<ApiResponse<CarResponse>> createCar(
            @Valid @RequestBody CarRequest request) {

        CarResponse response = carService.createCar(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Car listing created successfully",
                        response
                ));
    }

    // Public: Get approved cars
    @GetMapping
    public ResponseEntity<ApiResponse<List<CarResponse>>> getApprovedCars() {

        List<CarResponse> cars = carService.getApprovedCars();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Cars fetched successfully",
                        cars
                )
        );
    }

    // Admin: Get all car listings
    @GetMapping("/admin")
    public ResponseEntity<ApiResponse<List<CarResponse>>> getAllCarsForAdmin() {

        List<CarResponse> cars = carService.getAllCarsForAdmin();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "All car listings fetched successfully",
                        cars
                )
        );
    }

    // Admin: Get pending approval listings
    @GetMapping("/admin/pending")
    public ResponseEntity<ApiResponse<List<CarResponse>>> getPendingApprovalCars() {

        List<CarResponse> cars = carService.getPendingApprovalCars();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Pending car listings fetched successfully",
                        cars
                )
        );
    }

    // Seller: Get seller listings
    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<ApiResponse<List<CarResponse>>> getCarsBySeller(
            @PathVariable("sellerId") Long sellerId) {

        List<CarResponse> cars = carService.getCarsBySeller(sellerId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Seller cars fetched successfully",
                        cars
                )
        );
    }

    // Public: Get approved car details
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponse>> getCarById(
            @PathVariable("id") Long id) {

        CarResponse response = carService.getCarById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Car details fetched successfully",
                        response
                )
        );
    }

    // Update a car listing
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponse>> updateCar(
            @PathVariable("id") Long id,
            @Valid @RequestBody CarRequest request) {

        CarResponse response = carService.updateCar(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Car listing updated successfully",
                        response
                )
        );
    }

    // Admin: Approve a car
    @PatchMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<CarResponse>> approveCar(
            @PathVariable("id") Long id) {

        CarResponse response = carService.approveCar(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Car listing approved successfully",
                        response
                )
        );
    }

    // Admin: Reject a car
    @PatchMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<CarResponse>> rejectCar(
            @PathVariable("id") Long id) {

        CarResponse response = carService.rejectCar(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Car listing rejected successfully",
                        response
                )
        );
    }

    // Admin: Mark an approved car as sold
    @PatchMapping("/{id}/sold")
    public ResponseEntity<ApiResponse<CarResponse>> markCarAsSold(
            @PathVariable("id") Long id) {

        CarResponse response = carService.markCarAsSold(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Car marked as sold successfully",
                        response
                )
        );
    }

    // Deactivate a car listing
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateCar(
            @PathVariable("id") Long id) {

        carService.deactivateCar(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Car listing deactivated successfully",
                        null
                )
        );
    }
}
