package com.springstarter.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name="recipe_ingredients")
public class RecipeIngredient {

	@EmbeddedId 
    private RecipeIngredientId recipeIngredientId;
	

	
	@Column
	private int amount;
	
	@Column(name="measurement_abbreviation")
	private String measurementAbbreviation;
	
	@ManyToOne
	@JoinColumn(name = "recipe_id")
	@MapsId("recipeId")
	private Recipe recipe;
	
	@ManyToOne
	@JoinColumn(name="ingredient_id")
	@MapsId("ingredientId")
	private Ingredient ingredient;
	
	
	
	public RecipeIngredient() {
		super();
	}
	public RecipeIngredient(RecipeIngredientId recipeIngredientId, int amount, String measurementAbbreviation,
			Recipe recipe, Ingredient ingredient) {
		super();
		this.recipeIngredientId = recipeIngredientId;
		this.amount = amount;
		this.measurementAbbreviation = measurementAbbreviation;
		this.recipe = recipe;
		this.ingredient = ingredient;
	}
	public RecipeIngredientId getRecipeIngredientId() {
		return recipeIngredientId;
	}
	public void setRecipeIngredientId(RecipeIngredientId recipeIngredientId) {
		this.recipeIngredientId = recipeIngredientId;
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
	public Recipe getRecipe() {
		return recipe;
	}
	public void setRecipe(Recipe recipe) {
		this.recipe = recipe;
	}
	public Ingredient getIngredient() {
		return ingredient;
	}
	public void setIngredient(Ingredient ingredient) {
		this.ingredient = ingredient;
	} 
	

}
