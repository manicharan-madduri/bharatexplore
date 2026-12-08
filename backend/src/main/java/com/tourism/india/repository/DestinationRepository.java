package com.tourism.india.repository;

import com.tourism.india.entity.Destination;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DestinationRepository extends MongoRepository<Destination, Long>, DestinationRepositoryCustom {
    Optional<Destination> findBySlug(String slug);
    List<Destination> findByStateSlug(String stateSlug);
}
