package com.tourism.india.repository;

import com.tourism.india.entity.Destination;

import java.util.List;

public interface DestinationRepositoryCustom {
    List<Destination> findTopDestinationsByStateSlug(String stateSlug);

    List<String> findAllCategories();

    List<Destination> searchAndFilter(
            String query,
            String stateSlug,
            String category,
            String sort
    );

    List<Destination> searchAndFilterByCategories(
            String query,
            String stateSlug,
            List<String> categories,
            String sort
    );
}
