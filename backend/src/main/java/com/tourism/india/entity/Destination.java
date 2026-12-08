package com.tourism.india.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "destinations")
public class Destination {

    @Id
    private Long id;

    @Indexed
    private Long stateId;

    private String stateName;

    @Indexed
    private String stateSlug;

    @Transient
    private State state;

    private String name;

    @Indexed(unique = true)
    private String slug;

    private String cityOrDistrict;

    private String shortDescription;

    private String fullDescription;

    @Indexed
    private String category; // Historical, Religious, Nature, Wildlife, Beach, Adventure, Cultural, Monument

    private String coverImageUrl;

    private String bestTimeToVisit;

    private String estimatedVisitDuration;

    private String historicalSignificance;

    private String mainAttractions;

    private String travelTips;

    private String openingHours;

    private String entryFees;

    private BigDecimal latitude;

    private BigDecimal longitude;

    private List<DestinationPhoto> photos = new ArrayList<>();

    private DestinationRanking ranking;

    public Destination() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStateId() {
        return stateId;
    }

    public void setStateId(Long stateId) {
        this.stateId = stateId;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
        if (state != null) {
            this.stateId = state.getId();
            this.stateName = state.getName();
            this.stateSlug = state.getSlug();
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getStateSlug() {
        return stateSlug;
    }

    public void setStateSlug(String stateSlug) {
        this.stateSlug = stateSlug;
    }

    public String getCityOrDistrict() {
        return cityOrDistrict;
    }

    public void setCityOrDistrict(String cityOrDistrict) {
        this.cityOrDistrict = cityOrDistrict;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getFullDescription() {
        return fullDescription;
    }

    public void setFullDescription(String fullDescription) {
        this.fullDescription = fullDescription;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    public String getBestTimeToVisit() {
        return bestTimeToVisit;
    }

    public void setBestTimeToVisit(String bestTimeToVisit) {
        this.bestTimeToVisit = bestTimeToVisit;
    }

    public String getEstimatedVisitDuration() {
        return estimatedVisitDuration;
    }

    public void setEstimatedVisitDuration(String estimatedVisitDuration) {
        this.estimatedVisitDuration = estimatedVisitDuration;
    }

    public String getHistoricalSignificance() {
        return historicalSignificance;
    }

    public void setHistoricalSignificance(String historicalSignificance) {
        this.historicalSignificance = historicalSignificance;
    }

    public String getMainAttractions() {
        return mainAttractions;
    }

    public void setMainAttractions(String mainAttractions) {
        this.mainAttractions = mainAttractions;
    }

    public String getTravelTips() {
        return travelTips;
    }

    public void setTravelTips(String travelTips) {
        this.travelTips = travelTips;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public String getEntryFees() {
        return entryFees;
    }

    public void setEntryFees(String entryFees) {
        this.entryFees = entryFees;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public List<DestinationPhoto> getPhotos() {
        return photos;
    }

    public void setPhotos(List<DestinationPhoto> photos) {
        this.photos = photos;
    }

    public DestinationRanking getRanking() {
        return ranking;
    }

    public void setRanking(DestinationRanking ranking) {
        this.ranking = ranking;
    }
}
