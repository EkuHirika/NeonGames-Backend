package neon.model.service;

import java.util.List;

import neon.model.entities.User;

public interface UserService {
	
	User findByNameAndPassword(String username, String password);

	User findById(int id); 
	
	void addUser(User user);

	List<User> getAllUsers();
	
	User getUserById(int id);
	
	void updateUser(User user);
}
