package com.manacars.carImages.service.impl;


import com.manacars.car.entity.Car;
import com.manacars.car.repository.CarRepository;
import com.manacars.carImages.dto.CarImageResponse;
import com.manacars.carImages.entity.CarImage;
import com.manacars.carImages.repository.CarImageRepository;
import com.manacars.carImages.service.CarImageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class CarImageServiceImpl implements CarImageService {

    private final CarImageRepository carImageRepository;
    private final CarRepository carRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public CarImageServiceImpl(
            CarImageRepository carImageRepository,
            CarRepository carRepository) {

        this.carImageRepository = carImageRepository;
        this.carRepository = carRepository;
    }

    @Override
    @Transactional
    public void uploadImages(Long carId, List<MultipartFile> files) {

        // 1. Check whether car exists
        Car car = carRepository.findById(carId)
                .orElseThrow(() ->
                        new RuntimeException("Car not found"));

        if (files == null || files.isEmpty()) {
            throw new RuntimeException("Please select images");
        }

        if (files.size() > 10) {
            throw new RuntimeException("Maximum 10 images allowed");
        }

        // 2. Create car-specific folder
        Path carFolder = Paths.get(uploadDir)
                .toAbsolutePath()
                .normalize()
                .resolve("car-" + carId);

        try {
            Files.createDirectories(carFolder);

            // 3. Save each image
            for (MultipartFile file : files) {

                if (file.isEmpty()) {
                    continue;
                }

                // Basic image validation
                String contentType = file.getContentType();

                if (contentType == null ||
                        !List.of("image/jpeg", "image/png",
                                "image/webp","image/avif").contains(contentType)) {
                    throw new RuntimeException(
                            "Only JPG, PNG and WEBP images are allowed");
                }

                if (file.getSize() > 5 * 1024 * 1024) {
                    throw new RuntimeException(
                            "Each image must be 5 MB or smaller");
                }

                // 4. Generate unique filename
                String extension = switch (contentType) {
                    case "image/jpeg" -> ".jpg";
                    case "image/png" -> ".png";
                    case "image/webp" -> ".webp";
                    case "image/avif" -> ".avif";
                    default -> throw new RuntimeException(
                            "Unsupported image format");
                };

                String fileName = UUID.randomUUID() + extension;

                Path filePath = carFolder.resolve(fileName);

                // 5. Store actual image in local folder
                Files.copy(file.getInputStream(), filePath);

                // 6. Store image URL in database
                CarImage carImage = new CarImage();

                carImage.setCar(car);
                carImage.setImageUrl(
                        "/uploads/cars/car-" + carId + "/" + fileName);

                // First image becomes primary if none exists
                boolean hasPrimary = carImageRepository
                        .findByCarIdOrderByIsPrimaryDesc(carId)
                        .stream()
                        .anyMatch(image -> Boolean.TRUE.equals(
                                image.getPrimary()));

                carImage.setPrimary(!hasPrimary);

                carImageRepository.save(carImage);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload images", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarImageResponse> getCarImages(Long carId) {

        // Check whether car exists
        carRepository.findById(carId)
                .orElseThrow(() ->
                        new RuntimeException("Car not found"));

        // Fetch images, primary image first
        List<CarImage> images =
                carImageRepository
                        .findByCarIdOrderByIsPrimaryDesc(carId);

        // Convert entity to DTO
        return images.stream()
                .map(image -> new CarImageResponse(
                        image.getId(),
                        image.getImageUrl(),
                        image.getPrimary()
                ))
                .toList();
    }
}

