package com.springstarter.dto;

import java.util.Set;

public class CategoryDTO {
	
	private Long categoryId;
	private String categoryName;

	private Set<String> recipeTitles;
	
	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public Set<String> getRecipeTitles() {
		return recipeTitles;
	}

	public void setRecipeTitles(Set<String> recipeTitles) {
		this.recipeTitles = recipeTitles;
	}
	
	
}
