package com.manacars.carImages.dto;

public class CarImageResponse {

    private Long id;
    private String imageUrl;
    private Boolean primary;

    public CarImageResponse(
            Long id,
            String imageUrl,
            Boolean primary) {

        this.id = id;
        this.imageUrl = imageUrl;
        this.primary = primary;
    }

    public Long getId() {
        return id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Boolean getPrimary() {
        return primary;
    }
}