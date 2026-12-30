
package com.manacars.location.repository;

import com.manacars.location.entity.Location;
import com.manacars.location.entity.LocationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {

    List<Location> findByParentIsNullAndActiveTrueOrderByNameAsc();

    List<Location> findByParentIdAndActiveTrueOrderByNameAsc(Long parentId);

    List<Location> findByTypeAndActiveTrueOrderByNameAsc(LocationType type);

    boolean existsByParentIdAndNameIgnoreCase(Long parentId, String name);

    boolean existsByParentIsNullAndNameIgnoreCase(String name);

    boolean existsByParentIdAndNameIgnoreCaseAndIdNot(
            Long parentId, String name, Long id);

    boolean existsByParentIsNullAndNameIgnoreCaseAndIdNot(
            String name, Long id);
}
