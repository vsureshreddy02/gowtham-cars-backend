
package com.manacars.brand.service;

import com.manacars.brand.dto.BrandRequest;
import com.manacars.brand.dto.BrandResponse;

import java.util.List;

public interface BrandService {

    BrandResponse createBrand(BrandRequest request);

    List<BrandResponse> getAllBrands();

    BrandResponse getBrandById(Long id);

    BrandResponse updateBrand(Long id, BrandRequest request);

    void deactivateBrand(Long id);
}
