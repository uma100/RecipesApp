package com.springstarter.example.mapper;

import java.util.stream.Collectors;

import com.springstarter.dto.CategoryDTO;
import com.springstarter.model.Category;

public class CategoryMapper {
	
	public static CategoryDTO toCategoryDTO (Category category) {
		CategoryDTO categoryDTO = new CategoryDTO();
		
		categoryDTO.setCategoryId(category.getCategoryId());
		categoryDTO.setCategoryName(category.getCategoryName());
		categoryDTO.setRecipeTitles(category.getRecipes().stream().map(recipe->recipe.getRecipeTitle()).collect(Collectors.toSet()));
	
		return categoryDTO;
					
	}

}
