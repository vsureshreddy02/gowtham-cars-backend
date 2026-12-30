
package com.manacars.location.service.impl;

import com.manacars.location.dto.LocationRequest;
import com.manacars.location.dto.LocationResponse;
import com.manacars.location.entity.Location;
import com.manacars.location.entity.LocationType;
import com.manacars.location.mapper.LocationMapper;
import com.manacars.location.repository.LocationRepository;
import com.manacars.location.service.LocationService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LocationServiceImpl implements LocationService {

    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;

    public LocationServiceImpl(
            LocationRepository locationRepository,
            LocationMapper locationMapper) {
        this.locationRepository = locationRepository;
        this.locationMapper = locationMapper;
    }

    @Override
    public LocationResponse createLocation(LocationRequest request) {

        String name = request.getName().trim();
        LocationType type = request.getType();

        Location parent = validateAndGetParent(type, request.getParentId());

        boolean duplicate;

        if (parent == null) {
            duplicate = locationRepository
                    .existsByParentIsNullAndNameIgnoreCase(name);
        } else {
            duplicate = locationRepository
                    .existsByParentIdAndNameIgnoreCase(parent.getId(), name);
        }

        if (duplicate) {
            throw new RuntimeException("Location already exists under this parent");
        }

        Location location = new Location();
        location.setName(name);
        location.setType(type);
        location.setParent(parent);
        location.setActive(true);

        return locationMapper.toResponse(locationRepository.save(location));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LocationResponse> getLocations(Long parentId) {

        List<Location> locations;

        if (parentId == null) {
            locations = locationRepository
                    .findByParentIsNullAndActiveTrueOrderByNameAsc();
        } else {
            locations = locationRepository
                    .findByParentIdAndActiveTrueOrderByNameAsc(parentId);
        }

        return locations.stream()
                .map(locationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LocationResponse> getStates() {

        return locationRepository
                .findByTypeAndActiveTrueOrderByNameAsc(LocationType.STATE)
                .stream()
                .map(locationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LocationResponse getLocationById(Long id) {

        Location location = locationRepository.findById(id)
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Active location not found: " + id));

        return locationMapper.toResponse(location);
    }

    @Override
    public LocationResponse updateLocation(
            Long id, LocationRequest request) {

        Location location = locationRepository.findById(id)
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Active location not found: " + id));

        String newName = request.getName().trim();

        boolean duplicate;

        if (location.getParent() == null) {
            duplicate = locationRepository
                    .existsByParentIsNullAndNameIgnoreCaseAndIdNot(newName, id);
        } else {
            duplicate = locationRepository
                    .existsByParentIdAndNameIgnoreCaseAndIdNot(
                            location.getParent().getId(), newName, id);
        }

        if (duplicate) {
            throw new RuntimeException("Location already exists under this parent");
        }

        location.setName(newName);

        return locationMapper.toResponse(locationRepository.save(location));
    }

    @Override
    public void deactivateLocation(Long id) {

        Location location = locationRepository.findById(id)
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Active location not found: " + id));

        boolean hasActiveChildren = !locationRepository
                .findByParentIdAndActiveTrueOrderByNameAsc(id).isEmpty();

        if (hasActiveChildren) {
            throw new RuntimeException(
                    "Deactivate child locations before deactivating this location");
        }

        location.setActive(false);
        locationRepository.save(location);
    }

    private Location validateAndGetParent(
            LocationType type, Long parentId) {

        if (type == LocationType.STATE) {
            if (parentId != null) {
                throw new RuntimeException("A state cannot have a parent");
            }
            return null;
        }

        if (parentId == null) {
            throw new RuntimeException(
                    "Parent location is required for " + type);
        }

        Location parent = locationRepository.findById(parentId)
                .filter(item -> Boolean.TRUE.equals(item.getActive()))
                .orElseThrow(() ->
                        new RuntimeException("Parent location not found: " + parentId));

        LocationType expectedParentType = switch (type) {
            case DISTRICT -> LocationType.STATE;
            case MANDAL -> LocationType.DISTRICT;
            case TOWN -> LocationType.MANDAL;
            default -> throw new RuntimeException("Invalid location type");
        };

        if (parent.getType() != expectedParentType) {
            throw new RuntimeException(
                    type + " must belong to a " + expectedParentType);
        }

        return parent;
    }
}
