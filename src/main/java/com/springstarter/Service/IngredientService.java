package com.springstarter.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.springstarter.dto.IngredientDTO;
import com.springstarter.model.Ingredient;


public interface IngredientService {
	
//	Page<IngredientDTO> getAllIngredients(Pageable pageable);
	IngredientDTO getIngredientById(Long id);
	IngredientDTO saveIngredient(Ingredient ingredient);
	IngredientDTO updateIngredient(Long id, IngredientDTO updatedIngredient);
	void deleteIngredient(Long id);
	List<IngredientDTO> getAllIngredients();


}
