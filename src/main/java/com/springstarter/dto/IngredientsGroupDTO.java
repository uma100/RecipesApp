package com.springstarter.dto;

import java.util.List;

public class IngredientsGroupDTO {

		private Long groupId;
	
		private String groupName;
		
		private List<String> ingredientNames;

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

		public List<String> getIngredientNames() {
			return ingredientNames;
		}

		public void setIngredientNames(List<String> ingredientNames) {
			this.ingredientNames = ingredientNames;
		}



		
		
}
