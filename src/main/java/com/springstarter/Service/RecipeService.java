package com.springstarter.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.springstarter.dto.RecipeDTO;
import com.springstarter.dto.RecipeRequestDTO;
import com.springstarter.model.Recipe;

public interface RecipeService {
	
	Page<RecipeDTO> getAllRecipes(Pageable pageable);
	List<RecipeDTO> getAllRecipes();
	RecipeDTO getRecipeById(Long id);
	RecipeDTO createRecipe(RecipeRequestDTO recipe);
	RecipeDTO updateRecipe(Long id, RecipeRequestDTO recipe);
	void deleteRecipe(Long id);

}
