package com.springstarter.service.exceptions;

public class RecipeNotFoundException extends RuntimeException {

	public RecipeNotFoundException() {
	
	}
	
	public RecipeNotFoundException (String message) {
		super (message);
	}
	
	
}
