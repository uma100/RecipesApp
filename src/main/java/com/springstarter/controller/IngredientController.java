package com.springstarter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springstarter.Service.IngredientService;
import com.springstarter.Service.RecipeService;
import com.springstarter.dto.IngredientDTO;
import com.springstarter.dto.RecipeDTO;

@RestController
@RequestMapping("api/ingredients")
@CrossOrigin( origins = { "http://localhost:5173"})
public class IngredientController {
	
	@Autowired
	private IngredientService ingredientService;
	
	@GetMapping("/allIngredients")
	public ResponseEntity<List<IngredientDTO>> getAlIngredientDTOs() {
	    return new ResponseEntity<>(ingredientService.getAllIngredients(), HttpStatus.OK);
	  }

	
	
	
}
