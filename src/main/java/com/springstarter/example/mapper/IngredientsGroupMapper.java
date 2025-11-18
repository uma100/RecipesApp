package com.springstarter.example.mapper;

import com.springstarter.dto.IngredientsGroupDTO;
import com.springstarter.model.IngredientsGroup;

public class IngredientsGroupMapper {
	
	public static IngredientsGroupDTO toIngredientsGroupDTO (IngredientsGroup ingredientsGroup) {
		
		IngredientsGroupDTO ingredientsGroupDTO= new IngredientsGroupDTO();
		ingredientsGroupDTO.setGroupId(ingredientsGroup.getGroupId());
		ingredientsGroupDTO.setGroupName(ingredientsGroup.getGroupName());
		ingredientsGroupDTO.setIngredientNames(ingredientsGroup.getIngredients().stream().map(ingredient -> ingredient.getIngredientName()).toList());
		return ingredientsGroupDTO;
		
	}

}
