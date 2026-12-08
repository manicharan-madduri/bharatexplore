package com.tourism.india.entity;

import org.springframework.data.annotation.Transient;

public class DestinationPhoto {

    private Long id;

    @Transient
    private Destination destination;

    private String imageUrl;

    private String altText;

    private Integer displayOrder;

    private String sourceUrl;

    public DestinationPhoto() {}

    public DestinationPhoto(Destination destination, String imageUrl, String altText, Integer displayOrder, String sourceUrl) {
        this.destination = destination;
        this.imageUrl = imageUrl;
        this.altText = altText;
        this.displayOrder = displayOrder;
        this.sourceUrl = sourceUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }
}
