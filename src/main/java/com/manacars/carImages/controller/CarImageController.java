package com.manacars.carImages.controller;


import com.manacars.carImages.dto.CarImageResponse;
import com.manacars.carImages.service.CarImageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cars")
public class CarImageController {

    private final CarImageService carImageService;

    public CarImageController(CarImageService carImageService) {
        this.carImageService = carImageService;
    }

    @PostMapping(
            value = "/{carId}/images",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<String> uploadImages(
            @PathVariable Long carId,
            @RequestParam("files") List<MultipartFile> files) {

        carImageService.uploadImages(carId, files);

        return ResponseEntity.ok(
                "Car images uploaded successfully"
        );
    }

    @GetMapping("/{carId}/images")
    public ResponseEntity<List<CarImageResponse>> getCarImages(
            @PathVariable Long carId) {

        List<CarImageResponse> images =
                carImageService.getCarImages(carId);

        return ResponseEntity.ok(images);
    }
}
