package com.Recipe.Repository;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Recipe.Entity.Recipee;

public interface RecipeRepository extends JpaRepository<Recipee,Long>{

	List<Recipee> findAll(Specification<Recipee> spec);
	
}
