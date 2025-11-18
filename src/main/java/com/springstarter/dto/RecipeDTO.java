package com.springstarter.dto;

import java.util.List;
import java.util.Set;

public class RecipeDTO {
	
	private Long recipeId;
	private String recipeTitle;
	
	private List <RecipeIngredientDTO> ingredients;
	
	
	private String instructions;
	
	private String hyperLinkVideo;

	private String hyperLinkImage;
	
	private Set <CategoryDTO> categories;

	public Long getRecipeId() {
		return recipeId;
	}

	public void setRecipeId(Long recipeId) {
		this.recipeId = recipeId;
	}

	public String getRecipeTitle() {
		return recipeTitle;
	}

	public void setRecipeTitle(String recipeTitle) {
		this.recipeTitle = recipeTitle;
	}


	public List<RecipeIngredientDTO> getIngredients() {
		return ingredients;
	}

	public void setIngredients(List<RecipeIngredientDTO> ingredients) {
		this.ingredients = ingredients;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getHyperLinkVideo() {
		return hyperLinkVideo;
	}

	public void setHyperLinkVideo(String hyperLinkVideo) {
		this.hyperLinkVideo = hyperLinkVideo;
	}

	public String getHyperLinkImage() {
		return hyperLinkImage;
	}

	public void setHyperLinkImage(String hyperLinkImage) {
		this.hyperLinkImage = hyperLinkImage;
	}

	public Set<CategoryDTO> getCategories() {
		return categories;
	}

	public void setCategories(Set<CategoryDTO> categories) {
		this.categories = categories;
	}



}
