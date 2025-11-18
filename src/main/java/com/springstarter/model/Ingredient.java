package com.springstarter.model;

import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name="ingredients")
public class Ingredient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	@Column(name ="ingredient_id")
	private Long ingredientId;
	
	@Column (name="ingredient_name")
	private String ingredientName;
	
	@ManyToOne
    @JoinColumn(name = "group_id")
	private IngredientsGroup ingredientsGroup;


	@OneToMany(mappedBy = "ingredient")
	List <RecipeIngredient> recipeIngredients= new ArrayList<>();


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


	public IngredientsGroup getIngredientsGroup() {
		return ingredientsGroup;
	}


	public void setIngredientsGroup(IngredientsGroup ingredientsGroup) {
		this.ingredientsGroup = ingredientsGroup;
	}


	public List<RecipeIngredient> getRecipeIngredients() {
		return recipeIngredients;
	}


	public void setRecipeIngredients(List<RecipeIngredient> recipeIngredients) {
		this.recipeIngredients = recipeIngredients;
	}
	
	

}
