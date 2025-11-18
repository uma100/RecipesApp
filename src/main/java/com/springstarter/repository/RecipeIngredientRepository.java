package com.springstarter.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.springstarter.model.RecipeIngredient;
import com.springstarter.model.RecipeIngredientId;


public interface RecipeIngredientRepository extends JpaRepository <RecipeIngredient, RecipeIngredientId>{

}
