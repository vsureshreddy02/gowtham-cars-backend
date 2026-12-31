
package com.manacars.car.repository;

import com.manacars.car.entity.Car;
import com.manacars.car.entity.ListingStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface CarRepository extends
        JpaRepository<Car, Long>,
        JpaSpecificationExecutor<Car> {

    // Get all cars belonging to a seller
    List<Car> findBySellerIdOrderByCreatedAtDesc(Long sellerId);

    // Get cars by listing status
    List<Car> findByListingStatusOrderByCreatedAtDesc(
            ListingStatus listingStatus);

    // Admin: Get all cars regardless of listing status
    List<Car> findAllByOrderByCreatedAtDesc();
}
