package com.springstarter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springstarter.Service.RecipeService;
import com.springstarter.dto.RecipeDTO;
import com.springstarter.dto.RecipeIngredientDTO;
import com.springstarter.dto.RecipeRequestDTO;
import com.springstarter.model.Recipe;


@RestController
@RequestMapping("api/recipes")
@CrossOrigin( origins = { "http://localhost:5173"})
public class RecipeController {
	
	@Autowired
	private RecipeService recipeService;
	
	
	@GetMapping("/allRecipes")
	public ResponseEntity<List<RecipeDTO>> getAllRecipes() {
		List<RecipeDTO> list = recipeService.getAllRecipes();
	    return new ResponseEntity<>(list, HttpStatus.OK);
	  }
	
	@GetMapping("/{recipeId}")
	public ResponseEntity<RecipeDTO> getRecipeById (@PathVariable Long recipeId) {
		RecipeDTO recipe =recipeService.getRecipeById(recipeId);
	    return new ResponseEntity<>(recipe, HttpStatus.OK);
	  }
	
	@PostMapping("/addRecipe")
	public ResponseEntity<RecipeDTO> addRecipe (@RequestBody RecipeRequestDTO recipeRequestDTO) {
		RecipeDTO savedRecipe =recipeService.createRecipe(recipeRequestDTO);
	    return new ResponseEntity<>(savedRecipe, HttpStatus.OK);
	  }
	
	

}
