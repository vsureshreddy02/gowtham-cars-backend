
package com.manacars.car.dto;

import com.manacars.car.entity.*;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CarRequest {

    @NotNull(message = "Brand ID is required")
    private Long brandId;

    @NotNull(message = "Model ID is required")
    private Long modelId;

    @NotNull(message = "Manufacturing year is required")
    @Min(value = 1980, message = "Invalid manufacturing year")
    private Integer manufacturingYear;

    private Integer registrationYear;

    @NotNull(message = "Fuel type is required")
    private FuelType fuelType;

    @NotNull(message = "Transmission type is required")
    private TransmissionType transmissionType;

    @NotNull(message = "Body type is required")
    private BodyType bodyType;

    @NotNull(message = "Kilometres driven is required")
    @PositiveOrZero(message = "Kilometres cannot be negative")
    private Integer kmsDriven;

    @NotNull(message = "Ownership type is required")
    private OwnershipType ownershipType;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "1.00", message = "Price must be greater than zero")
    private BigDecimal price;

    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;

    @NotNull(message = "Location ID is required")
    private Long locationId;

    @NotNull(message = "Seller ID is required")
    @Positive(message = "Invalid seller ID")
    private Long sellerId;

    public Long getBrandId() { return brandId; }
    public void setBrandId(Long brandId) { this.brandId = brandId; }

    public Long getModelId() { return modelId; }
    public void setModelId(Long modelId) { this.modelId = modelId; }

    public Integer getManufacturingYear() { return manufacturingYear; }
    public void setManufacturingYear(Integer manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }

    public Integer getRegistrationYear() { return registrationYear; }
    public void setRegistrationYear(Integer registrationYear) {
        this.registrationYear = registrationYear;
    }

    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }

    public TransmissionType getTransmissionType() { return transmissionType; }
    public void setTransmissionType(TransmissionType transmissionType) {
        this.transmissionType = transmissionType;
    }

    public BodyType getBodyType() { return bodyType; }
    public void setBodyType(BodyType bodyType) { this.bodyType = bodyType; }

    public Integer getKmsDriven() { return kmsDriven; }
    public void setKmsDriven(Integer kmsDriven) { this.kmsDriven = kmsDriven; }

    public OwnershipType getOwnershipType() { return ownershipType; }
    public void setOwnershipType(OwnershipType ownershipType) {
        this.ownershipType = ownershipType;
    }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }

    public Long getLocationId() { return locationId; }
    public void setLocationId(Long locationId) { this.locationId = locationId; }

    public Long getSellerId() { return sellerId; }
    public void setSellerId(Long sellerId) { this.sellerId = sellerId; }
}
