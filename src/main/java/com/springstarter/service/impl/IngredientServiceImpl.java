package com.springstarter.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.springstarter.Service.IngredientService;
import com.springstarter.dto.IngredientDTO;
import com.springstarter.example.mapper.IngredientMapper;
import com.springstarter.model.Ingredient;
import com.springstarter.repository.IngredientRepository;
import com.springstarter.service.exceptions.IngredientNotFoundException;



@Service
public class IngredientServiceImpl implements IngredientService{
	
	@Autowired
	private IngredientRepository ingredientRepository;
	
	@Autowired
	private IngredientMapper ingredientMapper;
	
	private static final Logger logger = LoggerFactory.getLogger(IngredientServiceImpl.class);
	
	
	public IngredientServiceImpl(IngredientRepository ingredientRepository) {
		//ingredientRepository = ingredientRepository;
	}

//	@Override
//	public Page<IngredientDTO> getAllIngredients(Pageable pageable) {
//		//return ingredientRepository.findAll(pageable);
//		return new Page<IngredientDTO> ();
//	}

	@Override
	public IngredientDTO getIngredientById(Long id) {
		try {
	//	return ingredientRepository.findById(id).orElseThrow(() -> new IngredientNotFoundException("Ingredient not found"));
			return new IngredientDTO();
		} catch (IngredientNotFoundException ie) {
			logger.error(ie.getMessage());
		}
		return null;
	}

	@Override
	public IngredientDTO saveIngredient(Ingredient ingredient) {
		//return ingredientRepository.save(ingredient);
		return new IngredientDTO();
		
	}

	@Override
	public void deleteIngredient(Long id) {
		ingredientRepository.deleteById(id);
		
	}

	@Override
	public IngredientDTO updateIngredient(Long id, IngredientDTO updatedIngredient) {
		
//		IngredientDTO existingIngredient = getIngredientById(id);
//		existingIngredient.setIngredientName(updatedIngredient.getIngredientName());
//		existingIngredient.setIngredientsGroup(updatedIngredient.getIngredientsGroup());
//		return saveIngredient(existingIngredient);
		return new IngredientDTO ();
		
	}

	@Override
	public List<IngredientDTO> getAllIngredients() {
		
		List<Ingredient> all = ingredientRepository.findAll();
		return all.stream().map(ingredient-> ingredientMapper.toIngredientDTO(ingredient)).toList();
	}
		

}
