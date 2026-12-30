
package com.manacars.car.service;

import com.manacars.car.dto.CarRequest;
import com.manacars.car.dto.CarResponse;

import java.util.List;

public interface CarService {

    CarResponse createCar(CarRequest request);

    List<CarResponse> getApprovedCars();

    CarResponse getCarById(Long id);

    List<CarResponse> getCarsBySeller(Long sellerId);

    CarResponse updateCar(Long id, CarRequest request);

    void deactivateCar(Long id);
}
