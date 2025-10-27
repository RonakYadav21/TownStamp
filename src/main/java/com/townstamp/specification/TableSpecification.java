package com.townstamp.specification;

import com.townstamp.entity.TableEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TableSpecification {

    public static Specification<TableEntity> getTables(
            String city,
            String state,
            String venueType,
            String theme,
            String genderPreference,
            Boolean isPremium,
            LocalDate fromDate,
            LocalDate toDate,
            String search
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // ✅ Filter: city
            if (city != null && !city.trim().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("city")), "%" + city.toLowerCase() + "%"));
            }

            // ✅ Filter: state
            if (state != null && !state.trim().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("state")), "%" + state.toLowerCase() + "%"));
            }

            // ✅ Filter: venue type
            if (venueType != null && !venueType.trim().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("venueType")), "%" + venueType.toLowerCase() + "%"));
            }

            // ✅ Filter: theme
            if (theme != null && !theme.trim().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("theme")), "%" + theme.toLowerCase() + "%"));
            }

            // ✅ Filter: gender preference
            if (genderPreference != null && !genderPreference.trim().isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("genderPreference")), genderPreference.toLowerCase()));
            }

            // ✅ Filter: premium
            if (isPremium != null) {
                predicates.add(cb.equal(root.get("isPremium"), isPremium));
            }

            // ✅ Filter: event date range
            if (fromDate != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("eventDate"), fromDate));
            }
            if (toDate != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("eventDate"), toDate));
            }

            // ✅ Search (match description, venue name, or aboutEvent)
            if (search != null && !search.trim().isEmpty()) {
                Predicate descMatch = cb.like(cb.lower(root.get("description")), "%" + search.toLowerCase() + "%");
                Predicate aboutMatch = cb.like(cb.lower(root.get("aboutEvent")), "%" + search.toLowerCase() + "%");
                Predicate venueMatch = cb.like(cb.lower(root.get("venueName")), "%" + search.toLowerCase() + "%");
                predicates.add(cb.or(descMatch, aboutMatch, venueMatch));
            }

            // ✅ Only active tables
            predicates.add(cb.isTrue(root.get("isActive")));

            assert query != null;
            query.orderBy(cb.desc(root.get("createdAt"))); // default sort
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

