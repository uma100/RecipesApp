package com.springstarter.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springstarter.model.Ingredient;

public interface IngredientRepository extends JpaRepository<Ingredient, Long>{

}
