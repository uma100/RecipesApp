package com.springstarter.example.mapper;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springstarter.dto.RecipeDTO;

import com.springstarter.model.Recipe;
import com.springstarter.repository.RecipeRepository;

@Component
public class RecipeMapper {

	@Autowired
	private RecipeRepository recipeRepository;
	@Autowired
	private RecipeIngredientMapper recipeIngredientMapper;
	
	public RecipeDTO toRecipeDTO (Recipe recipe) {
		
		RecipeDTO recipeDTO = new RecipeDTO();
		recipeDTO.setRecipeId(recipe.getRecipeId());
		recipeDTO.setRecipeTitle(recipe.getRecipeTitle());
		recipeDTO.setInstructions(recipe.getInstructions());
		recipeDTO.setIngredients(recipe.getRecipeIngredients().stream().map(recipeIngredient -> recipeIngredientMapper.toRecipeIngredientDTO(recipeIngredient)).toList());
		recipeDTO.setHyperLinkImage(recipe.getHyperLinkImage());
		recipeDTO.setHyperLinkVideo(recipe.getHyperLinkVideo());
		recipeDTO.setInstructions(recipe.getInstructions());
		recipeDTO.setCategories(recipe.getCategories().stream().map(category -> CategoryMapper.toCategoryDTO(category)).collect(Collectors.toSet()));
             
        return recipeDTO;
  	
		
	}
	public Recipe toRecipe (RecipeDTO recipeDTO) {
		
		Recipe recipe = new Recipe ();
		recipe.setRecipeTitle(recipeDTO.getRecipeTitle());
		recipeDTO.getIngredients().stream().forEach(recipeIngredientDTO -> recipe.addRecipeIngredient(recipeIngredientMapper.toRecipeIngredient(recipeIngredientDTO)));
		recipe.setRecipeId(recipeDTO.getRecipeId());
		return recipe;
	}
}
