package neon.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import neon.model.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer>{

	@Query("from Category c where c.name=?1")
	Category findByName(String categoryName);

}
