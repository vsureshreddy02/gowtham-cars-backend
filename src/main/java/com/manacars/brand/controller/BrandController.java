
package com.manacars.brand.controller;

import com.manacars.brand.dto.BrandRequest;
import com.manacars.brand.dto.BrandResponse;
import com.manacars.brand.service.BrandService;
import com.manacars.common.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BrandResponse>> createBrand(
            @Valid @RequestBody BrandRequest request) {

        System.out.println("BrandController createBrand API called");

        BrandResponse response = brandService.createBrand(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Brand created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BrandResponse>>> getAllBrands() {

        List<BrandResponse> brands = brandService.getAllBrands();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Brands fetched successfully", brands));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BrandResponse>> getBrandById(
            @PathVariable Long id) {

        BrandResponse brand = brandService.getBrandById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Brand fetched successfully", brand));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BrandResponse>> updateBrand(
            @PathVariable Long id,
            @Valid @RequestBody BrandRequest request) {

        BrandResponse brand = brandService.updateBrand(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Brand updated successfully", brand));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateBrand(
            @PathVariable Long id) {

        brandService.deactivateBrand(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Brand deactivated successfully", null));
    }
}
