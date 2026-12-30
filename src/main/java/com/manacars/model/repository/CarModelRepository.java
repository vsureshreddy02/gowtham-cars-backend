
package com.manacars.model.repository;

import com.manacars.model.entity.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarModelRepository extends JpaRepository<CarModel, Long> {

    List<CarModel> findByBrandIdAndActiveTrueOrderByNameAsc(Long brandId);

    boolean existsByBrandIdAndNameIgnoreCase(Long brandId, String name);

    boolean existsByBrandIdAndNameIgnoreCaseAndIdNot(
            Long brandId, String name, Long id);
}
