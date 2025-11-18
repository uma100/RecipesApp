package com.springstarter.example.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springstarter.dto.RecipeIngredientDTO;
import com.springstarter.model.Ingredient;
import com.springstarter.model.RecipeIngredient;
import com.springstarter.model.RecipeIngredientId;
import com.springstarter.repository.IngredientRepository;
import com.springstarter.repository.RecipeRepository;

@Component
public class RecipeIngredientMapper {
	
	@Autowired
	IngredientRepository ingredientRepository;
	@Autowired
	RecipeRepository recipeRepository;
	
	public RecipeIngredientDTO toRecipeIngredientDTO (RecipeIngredient recipeIngredient) {
		
		RecipeIngredientDTO recipeIngredientDTO = new RecipeIngredientDTO();
		recipeIngredientDTO.setIngredientId(recipeIngredient.getRecipeIngredientId().getIngredientId());
		recipeIngredientDTO.setRecipeId(recipeIngredient.getRecipeIngredientId().getRecipeId());
		recipeIngredientDTO.setMeasurementAbbreviation(recipeIngredient.getMeasurementAbbreviation());
		recipeIngredientDTO.setAmount(recipeIngredient.getAmount());
		recipeIngredientDTO.setRecipeName(recipeIngredient.getRecipe().getRecipeTitle());
		recipeIngredientDTO.setIngredientName(recipeIngredient.getIngredient().getIngredientName());
		return recipeIngredientDTO;
	}

	public  RecipeIngredient toRecipeIngredient (RecipeIngredientDTO recipeIngredientDTO) {
		RecipeIngredient recipeIngredient = new RecipeIngredient ();
		//you need to find the Ingredient by the ingredientID
		recipeIngredient.setAmount(recipeIngredientDTO.getAmount());
		System.out.println(recipeIngredientDTO.getIngredientId());
		Long id = recipeIngredientDTO.getIngredientId();
		Ingredient ingredient = ingredientRepository.findById(recipeIngredientDTO.getIngredientId()).orElseThrow(()->new RuntimeException());
		recipeIngredient.setIngredient(ingredient);
		if (recipeIngredientDTO.getRecipeId()!=null){
			recipeIngredient.setRecipe(recipeRepository.findById(recipeIngredientDTO.getRecipeId()).orElseThrow(()->new RuntimeException()));
		}
		recipeIngredient.setMeasurementAbbreviation(recipeIngredientDTO.getMeasurementAbbreviation());
	
		return recipeIngredient;
	
	}
	
	
	
	
	
	

}
