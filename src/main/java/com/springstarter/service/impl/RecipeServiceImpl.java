package com.springstarter.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.springstarter.Service.RecipeService;
import com.springstarter.dto.RecipeDTO;
import com.springstarter.dto.RecipeIngredientDTO;
import com.springstarter.dto.RecipeRequestDTO;
import com.springstarter.example.mapper.IngredientMapper;
import com.springstarter.example.mapper.RecipeIngredientMapper;
import com.springstarter.example.mapper.RecipeMapper;
import com.springstarter.model.Ingredient;
import com.springstarter.model.Recipe;
import com.springstarter.model.RecipeIngredient;
import com.springstarter.repository.IngredientRepository;
import com.springstarter.repository.RecipeIngredientRepository;
import com.springstarter.repository.RecipeRepository;
import com.springstarter.service.exceptions.RecipeNotFoundException;

@Service
public class RecipeServiceImpl implements RecipeService {

	@Autowired
	private final IngredientMapper ingredientMapper;
    
    @Autowired	
    private RecipeIngredientMapper recipeIngredientMapper;
	
    @Autowired	
	private RecipeRepository recipeRepository;
    
  
    @Autowired 
    private RecipeIngredientRepository recipeIngreientRepository;
    
	@Autowired	
	private RecipeMapper recipeMapper;
	
	@Autowired
	private IngredientRepository ingredientRepository;
	
	private static final Logger logger = LoggerFactory.getLogger(RecipeServiceImpl.class);
	
	
	public RecipeServiceImpl(RecipeRepository recipeRepository, IngredientMapper ingredientMapper) {
		this.recipeRepository = recipeRepository;
		this.ingredientMapper = ingredientMapper;
	}
	
	@Override
	public Page<RecipeDTO> getAllRecipes(Pageable pageable) {
		//return recipeRepository.findAll(pageable);
		return null;
		
	}

	@Override
	public RecipeDTO getRecipeById(Long id) {

		try {
			Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new RecipeNotFoundException("Recipe " + id + " does not exist"));
			return recipeMapper.toRecipeDTO(recipe);
		}catch(RecipeNotFoundException e) {
			logger.info(e.getMessage());
		}
		return null;
		
	}
	@Override
	public RecipeDTO createRecipe(RecipeRequestDTO recipeRequestDTO) {

		Recipe recipe= new Recipe ();
		recipe.setInstructions(recipeRequestDTO.getInstructions());
		recipe.setRecipeTitle(recipeRequestDTO.getRecipeTitle());
		
		recipeRepository.save(recipe); //we get a new recipe with an id.
		

		List<Ingredient> ingredients = ingredientRepository.findAllById(recipeRequestDTO.getRecipeIngredientIds());
		ingredients.stream().forEach(ingredient->
		{
			RecipeIngredient recipeIngredient= new RecipeIngredient();
			recipeIngredient.setIngredient(ingredient);
			recipe.addRecipeIngredient(recipeIngredient);
		
		});
				
		
		return recipeMapper.toRecipeDTO(recipeRepository.save(recipe));
		
		
	}

	@Override
	public void deleteRecipe(Long id) {
		
		recipeRepository.deleteById(id);
		
	}

	@Override
	public RecipeDTO updateRecipe(Long id, RecipeRequestDTO recipeToUpdate) {
		
	 
	 /*Recipe recipe = new Recipe();
	
	 recipe = recipeRepository.findById(recipeToUpdate.getRecipeId());
		
		recipe.setCategories(updatedRecipe.getCategories());
		existingRecipe.setHyperLinkImage(updatedRecipe.getHyperLinkImage());
		existingRecipe.setHyperLinkVideo(updatedRecipe.getHyperLinkVideo());
		existingRecipe.setRecipeIngredients(updatedRecipe.getRecipeIngredients());
		existingRecipe.setInstructions(updatedRecipe.getInstructions());
		existingRecipe.setRecipeTitle(updatedRecipe.getRecipeTitle());
		
		return saveRecipe(existingRecipe); */
		return null;
		
	}

	@Override
	public List<RecipeDTO> getAllRecipes() {
		return recipeRepository.findAll().stream().map(recipe-> recipeMapper.toRecipeDTO(recipe)).toList();
	}

	

	
}
