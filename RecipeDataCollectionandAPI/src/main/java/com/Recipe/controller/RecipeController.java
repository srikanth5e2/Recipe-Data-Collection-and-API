package com.Recipe.controller;
import java.util.List;
import java.util.Map;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.Recipe.Entity.Recipee;
import com.Recipe.Service.RecipeService;
import com.Recipe.specification.RecipeSpecifications;

@RestController
public class RecipeController {
	private final RecipeService service;

    public RecipeController(RecipeService service) {
        this.service = service;
    }
    @PostMapping("/save")
    public Recipee createRecipe(@RequestBody Recipee recipe) {
        return service.saveRecipe(recipe);
    }


    // ✅ GET /recipes → fetch all recipes sorted by rating
    @GetMapping("/recipes")
    public List<Recipee> getAllRecipes() {
        return service.getAllRecipes();
    }
    // ✅ GET /recipes/search?title=pie&cuisine=Southern&rating=4.5&total_time=30
    @GetMapping("/recipes/search")
    public List<Recipee> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) Float rating,
            @RequestParam(required = false) Integer total_time) {

        Specification<Recipee> spec = Specification
                .where(RecipeSpecifications.titleContains(title))
                .and(RecipeSpecifications.hasCuisine(cuisine))
                .and(RecipeSpecifications.ratingGreaterThanOrEqual(rating))
                .and(RecipeSpecifications.totalTimeLessThanOrEqual(total_time));

        return service.searchRecipes(spec);
    }
}
