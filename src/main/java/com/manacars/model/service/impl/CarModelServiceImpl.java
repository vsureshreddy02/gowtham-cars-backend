
package com.manacars.model.service.impl;

import com.manacars.brand.entity.Brand;
import com.manacars.brand.repository.BrandRepository;
import com.manacars.model.dto.CarModelRequest;
import com.manacars.model.dto.CarModelResponse;
import com.manacars.model.entity.CarModel;
import com.manacars.model.mapper.CarModelMapper;
import com.manacars.model.repository.CarModelRepository;
import com.manacars.model.service.CarModelService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CarModelServiceImpl implements CarModelService {

    private final CarModelRepository carModelRepository;
    private final BrandRepository brandRepository;
    private final CarModelMapper carModelMapper;

    public CarModelServiceImpl(
            CarModelRepository carModelRepository,
            BrandRepository brandRepository,
            CarModelMapper carModelMapper) {

        this.carModelRepository = carModelRepository;
        this.brandRepository = brandRepository;
        this.carModelMapper = carModelMapper;
    }

    @Override
    public CarModelResponse createModel(Long brandId, CarModelRequest request) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() ->
                        new RuntimeException("Brand not found: " + brandId));

        if (!Boolean.TRUE.equals(brand.getActive())) {
            throw new RuntimeException("Cannot add model to an inactive brand");
        }

        if (carModelRepository.existsByBrandIdAndNameIgnoreCase(
                brandId, request.getName())) {
            throw new RuntimeException("Model already exists for this brand");
        }

        CarModel carModel = new CarModel();
        carModel.setName(request.getName().trim());
        carModel.setBrand(brand);
        carModel.setActive(true);

        CarModel savedModel = carModelRepository.save(carModel);

        return carModelMapper.toResponse(savedModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarModelResponse> getModelsByBrand(Long brandId) {

        if (!brandRepository.existsById(brandId)) {
            throw new RuntimeException("Brand not found: " + brandId);
        }

        return carModelRepository
                .findByBrandIdAndActiveTrueOrderByNameAsc(brandId)
                .stream()
                .map(carModelMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CarModelResponse getModelById(Long id) {

        CarModel carModel = carModelRepository.findById(id)
                .filter(model -> Boolean.TRUE.equals(model.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Active model not found: " + id));

        return carModelMapper.toResponse(carModel);
    }

    @Override
    public CarModelResponse updateModel(Long id, CarModelRequest request) {

        CarModel carModel = carModelRepository.findById(id)
                .filter(model -> Boolean.TRUE.equals(model.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Active model not found: " + id));

        String newName = request.getName().trim();

        if (carModelRepository.existsByBrandIdAndNameIgnoreCaseAndIdNot(
                carModel.getBrand().getId(), newName, id)) {
            throw new RuntimeException("Model already exists for this brand");
        }

        carModel.setName(newName);

        return carModelMapper.toResponse(carModelRepository.save(carModel));
    }

    @Override
    public void deactivateModel(Long id) {

        CarModel carModel = carModelRepository.findById(id)
                .filter(model -> Boolean.TRUE.equals(model.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Active model not found: " + id));

        carModel.setActive(false);

        carModelRepository.save(carModel);
    }
}
