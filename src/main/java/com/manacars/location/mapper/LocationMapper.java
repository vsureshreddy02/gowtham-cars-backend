
package com.manacars.location.mapper;

import com.manacars.location.dto.LocationResponse;
import com.manacars.location.entity.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationMapper {

    public LocationResponse toResponse(Location location) {

        LocationResponse response = new LocationResponse();

        response.setId(location.getId());
        response.setName(location.getName());
        response.setType(location.getType());
        response.setActive(location.getActive());
        response.setCreatedAt(location.getCreatedAt());

        if (location.getParent() != null) {
            response.setParentId(location.getParent().getId());
            response.setParentName(location.getParent().getName());
        }

        return response;
    }
}
