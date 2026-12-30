
package com.manacars.location.service;

import com.manacars.location.dto.LocationRequest;
import com.manacars.location.dto.LocationResponse;

import java.util.List;

public interface LocationService {

    LocationResponse createLocation(LocationRequest request);

    List<LocationResponse> getLocations(Long parentId);

    List<LocationResponse> getStates();

    LocationResponse getLocationById(Long id);

    LocationResponse updateLocation(Long id, LocationRequest request);

    void deactivateLocation(Long id);
}
