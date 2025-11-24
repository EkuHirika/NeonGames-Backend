package neon.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import neon.model.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	
	@Query("from User u where (u.username = ?1 or u.email = ?1) and u.password = ?2")
    User findByNameAndPassword(String username, String password);
}
