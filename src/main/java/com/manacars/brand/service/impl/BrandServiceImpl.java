
package com.manacars.brand.service.impl;

import com.manacars.brand.dto.BrandRequest;
import com.manacars.brand.dto.BrandResponse;
import com.manacars.brand.entity.Brand;
import com.manacars.brand.mapper.BrandMapper;
import com.manacars.brand.repository.BrandRepository;
import com.manacars.brand.service.BrandService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    public BrandServiceImpl(
            BrandRepository brandRepository,
            BrandMapper brandMapper) {
        this.brandRepository = brandRepository;
        this.brandMapper = brandMapper;
    }

    @Override
    public BrandResponse createBrand(BrandRequest request) {

        if (brandRepository.existsByNameIgnoreCase(request.getName().trim())) {
            throw new IllegalArgumentException("Brand already exists");
        }

        Brand brand = new Brand();
        brand.setName(request.getName().trim());
        brand.setLogoUrl(request.getLogoUrl());
        brand.setActive(true);

        Brand savedBrand = brandRepository.save(brand);

        return brandMapper.toResponse(savedBrand);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BrandResponse> getAllBrands() {

        return brandRepository.findByActiveTrueOrderByNameAsc()
                .stream()
                .map(brandMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BrandResponse getBrandById(Long id) {

        Brand brand = brandRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Brand not found: " + id));

        if (!Boolean.TRUE.equals(brand.getActive())) {
            throw new IllegalArgumentException("Brand is inactive");
        }

        return brandMapper.toResponse(brand);
    }

    @Override
    public BrandResponse updateBrand(Long id, BrandRequest request) {

        Brand brand = brandRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Brand not found: " + id));

        String newName = request.getName().trim();

        if (!brand.getName().equalsIgnoreCase(newName)
                && brandRepository.existsByNameIgnoreCase(newName)) {
            throw new IllegalArgumentException("Brand already exists");
        }

        brand.setName(newName);
        brand.setLogoUrl(request.getLogoUrl());

        return brandMapper.toResponse(brandRepository.save(brand));
    }

    @Override
    public void deactivateBrand(Long id) {

        Brand brand = brandRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Brand not found: " + id));

        brand.setActive(false);
        brandRepository.save(brand);
    }
}
