package com.springstarter.dto;

import java.util.List;

public class IngredientDTO {
	
	private Long ingredientId;
	
	private String ingredientName;
	
	private IngredientsGroupDTO ingredientsGroup;
	
	private List <String> recipeTitles;


	public Long getIngredientId() {
		return ingredientId;
	}

	public void setIngredientId(Long ingredientId) {
		this.ingredientId = ingredientId;
	}

	public String getIngredientName() {
		return ingredientName;
	}

	public void setIngredientName(String ingredientName) {
		this.ingredientName = ingredientName;
	}

	public IngredientsGroupDTO getIngredientsGroup() {
		return ingredientsGroup;
	}

	public void setIngredientsGroup(IngredientsGroupDTO ingredientsGroup) {
		this.ingredientsGroup = ingredientsGroup;
		
	}

	public List<String> getRecipeTitles() {
		return recipeTitles;
	}

	public void setRecipeTitles(List<String> recipeTitles) {
		this.recipeTitles = recipeTitles;
	}

}
