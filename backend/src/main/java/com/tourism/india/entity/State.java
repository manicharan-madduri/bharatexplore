package com.tourism.india.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "states")
public class State {

    @Id
    private Long id;

    private String name;

    @Indexed(unique = true)
    private String slug;

    private String administrativeType; // STATE or UNION_TERRITORY

    private String region; // Northern, Southern, Eastern, Western, Central, North-Eastern, Islands

    private String capital;

    private String shortDescription;

    private String fullDescription;

    private String coverImageUrl;

    private String bestTimeToVisit;

    private int destinationCount;

    @Transient
    private List<Destination> destinations = new ArrayList<>();

    public State() {}

    public State(String name, String slug, String administrativeType, String region, String capital,
                 String shortDescription, String fullDescription, String coverImageUrl, String bestTimeToVisit) {
        this.name = name;
        this.slug = slug;
        this.administrativeType = administrativeType;
        this.region = region;
        this.capital = capital;
        this.shortDescription = shortDescription;
        this.fullDescription = fullDescription;
        this.coverImageUrl = coverImageUrl;
        this.bestTimeToVisit = bestTimeToVisit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getAdministrativeType() {
        return administrativeType;
    }

    public void setAdministrativeType(String administrativeType) {
        this.administrativeType = administrativeType;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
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

    public int getDestinationCount() {
        if (destinationCount > 0) {
            return destinationCount;
        }
        return destinations != null ? destinations.size() : 0;
    }

    public void setDestinationCount(int destinationCount) {
        this.destinationCount = destinationCount;
    }

    public List<Destination> getDestinations() {
        return destinations;
    }

    public void setDestinations(List<Destination> destinations) {
        this.destinations = destinations;
        if (destinations != null && !destinations.isEmpty()) {
            this.destinationCount = destinations.size();
        }
    }
}
