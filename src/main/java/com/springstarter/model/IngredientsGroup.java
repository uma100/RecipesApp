package com.springstarter.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="ingredient_groups")
public class IngredientsGroup {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)  
	@Column (name="group_id")
	private Long groupId;
	
	@Column (name="groupName")
	private String groupName;
	

	@OneToMany(mappedBy = "ingredientsGroup")
    private List<Ingredient> ingredients = new ArrayList <> ();


	public Long getGroupId() {
		return groupId;
	}


	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}


	public String getGroupName() {
		return groupName;
	}


	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}


	public List<Ingredient> getIngredients() {
		return ingredients;
	}


	public void setIngredients(List<Ingredient> ingredients) {
		this.ingredients = ingredients;
	}

}
