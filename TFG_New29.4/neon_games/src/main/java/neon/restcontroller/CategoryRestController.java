package neon.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import neon.model.entities.Category;
import neon.model.service.CategoryService;

@RestController
@CrossOrigin(origins = "*")
public class CategoryRestController {

	@Autowired
	private CategoryService categoryService;
	
	@GetMapping("/categories")
	public ResponseEntity<?> getAllPublications() {
		try {
			List<Category> categories = categoryService.getAllCategories();
		    if (categories.isEmpty()) {
		    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No categories found.");
		    }
		    return ResponseEntity.status(HttpStatus.OK).body(categories);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	    
	}
	
}
