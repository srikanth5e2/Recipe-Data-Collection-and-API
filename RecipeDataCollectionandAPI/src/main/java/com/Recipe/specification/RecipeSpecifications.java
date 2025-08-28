package com.Recipe.specification;

import org.springframework.data.jpa.domain.Specification;

import com.Recipe.Entity.Recipee;

public class RecipeSpecifications {
	public static Specification<Recipee> hasCuisine(String cuisine) {
        return (root, query, cb) -> cuisine == null ? null : cb.equal(root.get("cuisine"), cuisine);
    }

    public static Specification<Recipee> titleContains(String title) {
        return (root, query, cb) -> title == null ? null : cb.like(root.get("title"), "%" + title + "%");
    }

    public static Specification<Recipee> ratingGreaterThanOrEqual(Float rating) {
        return (root, query, cb) -> rating == null ? null : cb.greaterThanOrEqualTo(root.get("rating"), rating);
    }

    public static Specification<Recipee> totalTimeLessThanOrEqual(Integer time) {
        return (root, query, cb) -> time == null ? null : cb.lessThanOrEqualTo(root.get("total_time"), time);
    }

}
