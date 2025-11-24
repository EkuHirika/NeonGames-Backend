package neon.model.service;

import java.util.List;

import neon.model.entities.Category;

public interface CategoryService {
	
	List<Category>getAllCategories();

	Category findByName(String categoryName);

}
