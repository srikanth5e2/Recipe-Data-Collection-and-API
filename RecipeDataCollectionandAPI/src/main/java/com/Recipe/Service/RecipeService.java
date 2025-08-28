package com.Recipe.Service;

import java.util.List;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import com.Recipe.Entity.Recipee;
import com.Recipe.Repository.RecipeRepository;

@Service
public class RecipeService {
	private final RecipeRepository repo;

    public RecipeService(RecipeRepository repo) {
        this.repo = repo;
    }
    public Recipee saveRecipe(Recipee recipe) {
        return repo.save(recipe);
    }

    // ✅ Get all recipes sorted by rating (no pagination)
    public List<Recipee> getAllRecipes() {
    	return repo.findAll(org.springframework.data.domain.Sort.by(
                org.springframework.data.domain.Sort.Direction.DESC, "rating"));
    }

    // ✅ Search recipes with specifications
    public List<Recipee> searchRecipes(Specification<Recipee> spec) {
        return repo.findAll(spec);
    }

}
