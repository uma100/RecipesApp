package com.springstarter.dto;

import java.util.ArrayList;
import java.util.List;

import com.springstarter.model.RecipeIngredient;

public class RecipeRequestDTO {

	Long recipeId;
	String recipeTitle;
	List<Long> RecipeIngredientIds= new ArrayList<>();
	String instructions;
	public String getRecipeTitle() {
		return recipeTitle;
	}
	public void setRecipeTitle(String recipeTitle) {
		this.recipeTitle = recipeTitle;
	}
	
	

	public Long getRecipeId() {
		return recipeId;
	}
	public void setRecipeId(Long recipeId) {
		this.recipeId = recipeId;
	}
	public List<Long> getRecipeIngredientIds() {
		return RecipeIngredientIds;
	}
	public void setRecipeIngredientIds(List<Long> recipeIngredientIds) {
		RecipeIngredientIds = recipeIngredientIds;
	}
	public String getInstructions() {
		return instructions;
	}
	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}
	
	
	
}
