package com.springstarter.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="recipes")
public class Recipe {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="recipe_id")
	private Long recipeId;
	
	@Column(name="recipe_title")
	private String recipeTitle;
	
	@OneToMany	(mappedBy="recipe", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List <RecipeIngredient> recipeIngredients= new ArrayList<>();
	
	@Column
	private String instructions;
	
	@Column
	private String hyperLinkVideo;
	
	@Column
	private String hyperLinkImage;
	
	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
        name = "recipe_categories",
        joinColumns = @JoinColumn(name = "recipe_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
	private Set <Category> categories= new HashSet<>();

	

	public Long getRecipeId() {
		return recipeId;
	}

	public void setRecipeId(Long recipeId) {
		this.recipeId = recipeId;
	}

	public String getRecipeTitle() {
		return recipeTitle;
	}

	public void setRecipeTitle(String recipeTitle) {
		this.recipeTitle = recipeTitle;
	}


	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getHyperLinkVideo() {
		return hyperLinkVideo;
	}

	public void setHyperLinkVideo(String hyperLinkVideo) {
		this.hyperLinkVideo = hyperLinkVideo;
	}

	public String getHyperLinkImage() {
		return hyperLinkImage;
	}

	public void setHyperLinkImage(String hyperLinkImage) {
		this.hyperLinkImage = hyperLinkImage;
	}


	public List<RecipeIngredient> getRecipeIngredients() {
		return recipeIngredients;
	}

	public void setRecipeIngredients(List<RecipeIngredient> recipeIngredients) {
		this.recipeIngredients = recipeIngredients;
	}

	public void addRecipeIngredient(RecipeIngredient ri) {
	    recipeIngredients.add(ri);   
	    ri.setRecipe(this);
	}

	public void removeRecipeIngredient(RecipeIngredient ri) {
	    recipeIngredients.remove(ri);
	    ri.setRecipe(null);
	}
	
	public Set<Category> getCategories() {
		return categories;
	}

	public void setCategories(Set<Category> categories) {
		this.categories = categories;
	}

	

	
}
