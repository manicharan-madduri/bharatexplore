package com.tourism.india.repository;

import com.tourism.india.entity.Destination;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class DestinationRepositoryImpl implements DestinationRepositoryCustom {

    private final MongoTemplate mongoTemplate;

    public DestinationRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<Destination> findTopDestinationsByStateSlug(String stateSlug) {
        Query query = new Query(Criteria.where("stateSlug").is(stateSlug));
        query.with(Sort.by(
                Sort.Order.asc("ranking.rankPosition"),
                Sort.Order.asc("_id")
        ));
        return mongoTemplate.find(query, Destination.class);
    }

    @Override
    public List<String> findAllCategories() {
        List<String> categories = mongoTemplate.query(Destination.class)
                .distinct("category")
                .as(String.class)
                .all();
        return categories.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .sorted(Comparator.comparing(String::toLowerCase))
                .collect(Collectors.toList());
    }

    @Override
    public List<Destination> searchAndFilter(String queryText, String stateSlug, String category, String sort) {
        List<Criteria> criteriaList = buildBaseCriteria(queryText, stateSlug);
        if (category != null && !category.isBlank()) {
            String exactRegex = "^" + Pattern.quote(category.trim()) + "$";
            criteriaList.add(Criteria.where("category").regex(exactRegex, "i"));
        }
        return executeSearchQuery(criteriaList, sort);
    }

    @Override
    public List<Destination> searchAndFilterByCategories(String queryText, String stateSlug, List<String> categories, String sort) {
        List<Criteria> criteriaList = buildBaseCriteria(queryText, stateSlug);
        if (categories != null && !categories.isEmpty()) {
            String joined = categories.stream()
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Pattern::quote)
                    .collect(Collectors.joining("|"));
            if (!joined.isEmpty()) {
                criteriaList.add(Criteria.where("category").regex("^(" + joined + ")$", "i"));
            }
        }
        return executeSearchQuery(criteriaList, sort);
    }

    private List<Criteria> buildBaseCriteria(String queryText, String stateSlug) {
        List<Criteria> criteriaList = new ArrayList<>();
        if (queryText != null && !queryText.isBlank()) {
            String quoted = Pattern.quote(queryText.trim());
            criteriaList.add(new Criteria().orOperator(
                    Criteria.where("name").regex(quoted, "i"),
                    Criteria.where("cityOrDistrict").regex(quoted, "i"),
                    Criteria.where("stateName").regex(quoted, "i"),
                    Criteria.where("category").regex(quoted, "i")
            ));
        }
        if (stateSlug != null && !stateSlug.isBlank()) {
            criteriaList.add(Criteria.where("stateSlug").is(stateSlug));
        }
        return criteriaList;
    }

    private List<Destination> executeSearchQuery(List<Criteria> criteriaList, String sort) {
        Query mongoQuery = new Query();
        if (!criteriaList.isEmpty()) {
            mongoQuery.addCriteria(new Criteria().andOperator(criteriaList.toArray(new Criteria[0])));
        }
        if ("name".equalsIgnoreCase(sort)) {
            mongoQuery.with(Sort.by(
                    Sort.Order.asc("name"),
                    Sort.Order.asc("_id")
            ));
        } else {
            mongoQuery.with(Sort.by(
                    Sort.Order.asc("ranking.rankPosition"),
                    Sort.Order.asc("_id")
            ));
        }
        return mongoTemplate.find(mongoQuery, Destination.class);
    }
}
