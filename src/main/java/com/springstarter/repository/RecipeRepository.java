package com.springstarter.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.springstarter.model.Recipe;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
//	Page<Recipe> getAllRecipes(Pageable pageable);
//    Recipe getRecipeById(Long id);
//    Recipe saveRecipe(Recipe recipe);
//    void deleteRecipe(Long id);

}
