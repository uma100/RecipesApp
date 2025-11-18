package com.springstarter.dto;

import com.springstarter.model.RecipeIngredientId;
;

public class RecipeIngredientDTO {
	
	
    private Long recipeId;
    private Long IngredientId;
	private int amount;
	private String measurementAbbreviation;
	private String recipeName;
	private String ingredientName;

	

	public Long getRecipeId() {
		return recipeId;
	}

	public void setRecipeId(Long recipeId) {
		this.recipeId = recipeId;
	}

	public Long getIngredientId() {
		return IngredientId;
	}

	public void setIngredientId(Long ingredientId) {
		IngredientId = ingredientId;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public String getMeasurementAbbreviation() {
		return measurementAbbreviation;
	}

	public void setMeasurementAbbreviation(String measurementAbbreviation) {
		this.measurementAbbreviation = measurementAbbreviation;
	}


	public String getRecipeName() {
		return recipeName;
	}

	public void setRecipeName(String recipeName) {
		this.recipeName = recipeName;
	}

	public String getIngredientName() {
		return ingredientName;
	}

	public void setIngredientName(String ingredientName) {
		this.ingredientName = ingredientName;
	}


}
