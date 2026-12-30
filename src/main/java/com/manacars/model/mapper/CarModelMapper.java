
package com.manacars.model.mapper;

import com.manacars.model.dto.CarModelResponse;
import com.manacars.model.entity.CarModel;
import org.springframework.stereotype.Component;

@Component
public class CarModelMapper {

    public CarModelResponse toResponse(CarModel carModel) {

        CarModelResponse response = new CarModelResponse();

        response.setId(carModel.getId());
        response.setName(carModel.getName());
        response.setBrandId(carModel.getBrand().getId());
        response.setBrandName(carModel.getBrand().getName());
        response.setActive(carModel.getActive());
        response.setCreatedAt(carModel.getCreatedAt());

        return response;
    }
}
