package neon.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.Category;
import neon.model.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService{
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	public List<Category>getAllCategories(){
		return categoryRepository.findAll();
	}

	@Override
	public Category findByName(String categoryName) {
		return categoryRepository.findByName(categoryName);
	}

}
