package neon.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.User;
import neon.model.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public User findByNameAndPassword(String username, String password) {
		try {
			User user = userRepository.findByNameAndPassword(username, password);
			if (user!=null) {
				return user;
			}else {
				throw new RuntimeException("User or password are incorrect");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error finding user." );
		}
	}

	@Override
	public User findById(int id) {
		try {
			User user = userRepository.findById(id).orElse(null);
			if (user!=null) {
				return user;
			}else {
				throw new RuntimeException("User or password are incorrect");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error finding user." );
		}
	}

	@Override
	public void addUser(User user) {
		try {
			userRepository.save(user);
		} catch (Exception e) {
			throw new RuntimeException("Error adding user.");
		}
	}

	@Override
	public List<User> getAllUsers() {
		try {
			return userRepository.findAll();
		} catch (Exception e) {
			throw new RuntimeException("Error getting all users.");
		}
	}
	
	@Override
	public User getUserById(int id) {
		try {
			return userRepository.findById(id).orElse(null);
		} catch (Exception e) {
			throw new RuntimeException("Error getting user by id.");
		}
	}
	
	@Override
	public void updateUser(User user) {
		try {
			userRepository.save(user);
		} catch (Exception e) {
			throw new RuntimeException("Error updating user.");
		}
	}
}
