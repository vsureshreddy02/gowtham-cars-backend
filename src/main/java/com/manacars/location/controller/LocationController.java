
package com.manacars.location.controller;

import com.manacars.common.response.ApiResponse;
import com.manacars.location.dto.LocationRequest;
import com.manacars.location.dto.LocationResponse;
import com.manacars.location.service.LocationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LocationResponse>> createLocation(
            @Valid @RequestBody LocationRequest request) {

        LocationResponse response =
                locationService.createLocation(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Location created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LocationResponse>>> getLocations(
            @RequestParam(required = false) Long parentId) {

        List<LocationResponse> locations =
                locationService.getLocations(parentId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Locations fetched successfully", locations));
    }

    @GetMapping("/states")
    public ResponseEntity<ApiResponse<List<LocationResponse>>> getStates() {

        List<LocationResponse> states = locationService.getStates();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "States fetched successfully", states));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LocationResponse>> getLocationById(
            @PathVariable Long id) {

        LocationResponse response =
                locationService.getLocationById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Location fetched successfully", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LocationResponse>> updateLocation(
            @PathVariable Long id,
            @Valid @RequestBody LocationRequest request) {

        LocationResponse response =
                locationService.updateLocation(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Location updated successfully", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateLocation(
            @PathVariable Long id) {

        locationService.deactivateLocation(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Location deactivated successfully", null));
    }
}
