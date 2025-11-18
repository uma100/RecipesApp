package com.springstarter.example.mapper;
import org.springframework.stereotype.Component;

import com.springstarter.dto.IngredientDTO;
import com.springstarter.model.Ingredient;

@Component
public class IngredientMapper {
	
	public static IngredientDTO toIngredientDTO (Ingredient ingredient) {
		IngredientDTO ingredientDTO = new IngredientDTO ();
		ingredientDTO.setIngredientId(ingredient.getIngredientId());
		ingredientDTO.setIngredientName(ingredient.getIngredientName());
		ingredientDTO.setIngredientsGroup(IngredientsGroupMapper.toIngredientsGroupDTO(ingredient.getIngredientsGroup()));
		ingredientDTO.setRecipeTitles(ingredient.getRecipeIngredients().stream().map(recipeIngredient -> recipeIngredient.getRecipe().getRecipeTitle()).toList());
		
		return ingredientDTO;
		
	}
	
	public static Ingredient toIngredient (IngredientDTO ingredientDTO) {
		Ingredient ingredient = new Ingredient () ;
		
		ingredient.setIngredientName(ingredientDTO.getIngredientName());
		return ingredient;
		
	}
	
}
