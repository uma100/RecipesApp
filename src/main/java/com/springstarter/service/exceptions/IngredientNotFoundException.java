package com.springstarter.service.exceptions;

public class IngredientNotFoundException extends RuntimeException{
	
	public IngredientNotFoundException () {}
	public IngredientNotFoundException (String message) {
		super(message);
	}

}
