
package com.manacars.model.service;

import com.manacars.model.dto.CarModelRequest;
import com.manacars.model.dto.CarModelResponse;

import java.util.List;

public interface CarModelService {

    CarModelResponse createModel(Long brandId, CarModelRequest request);

    List<CarModelResponse> getModelsByBrand(Long brandId);

    CarModelResponse getModelById(Long id);

    CarModelResponse updateModel(Long id, CarModelRequest request);

    void deactivateModel(Long id);
}
