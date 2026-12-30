
package com.manacars.car.repository;

import com.manacars.car.entity.Car;
import com.manacars.car.entity.ListingStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface CarRepository extends
        JpaRepository<Car, Long>,
        JpaSpecificationExecutor<Car> {

    List<Car> findBySellerIdOrderByCreatedAtDesc(Long sellerId);

    List<Car> findByListingStatusOrderByCreatedAtDesc(
            ListingStatus listingStatus);
}

