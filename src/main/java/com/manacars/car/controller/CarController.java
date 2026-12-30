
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

    @PostMapping
    public ResponseEntity<ApiResponse<CarResponse>> createCar(
            @Valid @RequestBody CarRequest request) {

        CarResponse response = carService.createCar(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Car listing created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CarResponse>>> getApprovedCars() {

        List<CarResponse> cars = carService.getApprovedCars();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Cars fetched successfully", cars));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponse>> getCarById(
            @PathVariable Long id) {

        CarResponse response = carService.getCarById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car details fetched successfully", response));
    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<ApiResponse<List<CarResponse>>> getCarsBySeller(
            @PathVariable Long sellerId) {

        List<CarResponse> cars = carService.getCarsBySeller(sellerId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Seller cars fetched successfully", cars));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponse>> updateCar(
            @PathVariable Long id,
            @Valid @RequestBody CarRequest request) {

        CarResponse response = carService.updateCar(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car listing updated successfully", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateCar(
            @PathVariable Long id) {

        carService.deactivateCar(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car listing deactivated successfully", null));
    }
}
