
package com.manacars.brand.mapper;

import com.manacars.brand.dto.BrandResponse;
import com.manacars.brand.entity.Brand;
import org.springframework.stereotype.Component;

@Component
public class BrandMapper {

    public BrandResponse toResponse(Brand brand) {

        BrandResponse response = new BrandResponse();

        response.setId(brand.getId());
        response.setName(brand.getName());
        response.setLogoUrl(brand.getLogoUrl());
        response.setActive(brand.getActive());
        response.setCreatedAt(brand.getCreatedAt());

        return response;
    }
}
