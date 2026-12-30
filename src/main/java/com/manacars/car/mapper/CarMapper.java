
package com.manacars.car.mapper;

import com.manacars.car.dto.CarResponse;
import com.manacars.car.entity.Car;
import com.manacars.seller.entity.Seller;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    public CarResponse toResponse(Car car) {

        CarResponse response = new CarResponse();

        // Car details
        response.setId(car.getId());

        // Brand details
        response.setBrandId(car.getBrand().getId());
        response.setBrandName(car.getBrand().getName());

        // Model details
        response.setModelId(car.getModel().getId());
        response.setModelName(car.getModel().getName());

        // Vehicle specifications
        response.setManufacturingYear(car.getManufacturingYear());
        response.setRegistrationYear(car.getRegistrationYear());

        response.setFuelType(car.getFuelType());
        response.setTransmissionType(car.getTransmissionType());
        response.setBodyType(car.getBodyType());

        response.setKmsDriven(car.getKmsDriven());
        response.setOwnershipType(car.getOwnershipType());

        // Price and description
        response.setPrice(car.getPrice());
        response.setDescription(car.getDescription());

        // Location details
        response.setLocationId(car.getLocation().getId());
        response.setLocationName(car.getLocation().getName());

        // Seller details
        response.setSellerId(car.getSellerId());

        Seller seller = car.getSeller();

        if (seller != null) {
            response.setSellerName(seller.getName());
            response.setSellerPhone(seller.getPhone());
            response.setSellerType(seller.getSellerType());
            response.setSellerVerified(seller.getVerified());
        }

        // Listing details
        response.setListingStatus(car.getListingStatus());
        response.setCreatedAt(car.getCreatedAt());

        return response;
    }
}
