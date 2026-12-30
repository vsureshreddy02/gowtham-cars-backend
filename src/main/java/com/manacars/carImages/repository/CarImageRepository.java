package com.manacars.carImages.repository;


import com.manacars.carImages.entity.CarImage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarImageRepository
        extends JpaRepository<CarImage, Long> {

    List<CarImage> findByCarId(Long carId);

    List<CarImage> findByCarIdOrderByIsPrimaryDesc(Long carId);
}