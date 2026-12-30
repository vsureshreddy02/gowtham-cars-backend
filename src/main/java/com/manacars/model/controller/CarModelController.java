
package com.manacars.model.controller;

import com.manacars.common.response.ApiResponse;
import com.manacars.model.dto.CarModelRequest;
import com.manacars.model.dto.CarModelResponse;
import com.manacars.model.service.CarModelService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CarModelController {

    private final CarModelService carModelService;

    public CarModelController(CarModelService carModelService) {
        this.carModelService = carModelService;
    }

    @PostMapping("/brands/{brandId}/models")
    public ResponseEntity<ApiResponse<CarModelResponse>> createModel(
            @PathVariable Long brandId,
            @Valid @RequestBody CarModelRequest request) {

        CarModelResponse response =
                carModelService.createModel(brandId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Car model created successfully", response));
    }

    @GetMapping("/brands/{brandId}/models")
    public ResponseEntity<ApiResponse<List<CarModelResponse>>> getModels(
            @PathVariable Long brandId) {

        List<CarModelResponse> models =
                carModelService.getModelsByBrand(brandId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car models fetched successfully", models));
    }

    @GetMapping("/models/{id}")
    public ResponseEntity<ApiResponse<CarModelResponse>> getModelById(
            @PathVariable Long id) {

        CarModelResponse response = carModelService.getModelById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car model fetched successfully", response));
    }

    @PutMapping("/models/{id}")
    public ResponseEntity<ApiResponse<CarModelResponse>> updateModel(
            @PathVariable Long id,
            @Valid @RequestBody CarModelRequest request) {

        CarModelResponse response =
                carModelService.updateModel(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car model updated successfully", response));
    }

    @DeleteMapping("/models/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateModel(
            @PathVariable Long id) {

        carModelService.deactivateModel(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Car model deactivated successfully", null));
    }
}
