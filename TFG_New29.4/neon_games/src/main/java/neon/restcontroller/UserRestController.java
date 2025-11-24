package neon.restcontroller;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import neon.model.entities.Publication;
import neon.model.entities.User;
import neon.model.entities.UserType;
import neon.model.entities.dto.FindUserDTO;
import neon.model.entities.dto.UserDTO;
import neon.model.entities.dto.UserUpdateDTO;
import neon.model.service.PublicationService;
import neon.model.service.UserFollowerService;
import neon.model.service.UserService;
import neon.model.service.UserTypeService;

@RestController
@CrossOrigin(origins = "*")
public class UserRestController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserTypeService userTypeService;
	
	@Autowired
	private UserFollowerService userFollowerService;
	
	@Autowired
	private PublicationService publicationService;
	
	public UserType getType(int userType) {
		return userTypeService.getType(userType);
	}
	
	@PostMapping("/login")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> login(@RequestBody Map<String, String> credentials){
		try {
			String username = credentials.get("username");
	        String password = credentials.get("password");
	        
			User user = userService.findByNameAndPassword(username, password);
			if (user==null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User or password are incorrect.");
			}
			
	        //response.put("userId", user.getId());
	        user.setPassword("");
	        
			return ResponseEntity.status(HttpStatus.OK).body(user);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}
	
	@PostMapping("/signup")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> signup(@RequestBody UserDTO userDTO){
		try {
			User user = new User();
			user.setUsername(userDTO.getUsername());
			user.setPassword(userDTO.getPassword());
			user.setName(userDTO.getName());
			user.setEmail(userDTO.getEmail());
			user.setStartDate(new Date());
			user.setEnabled(true);
			user.setPublisher(false);
			user.setUserType(getType(1));
			
			userService.addUser(user);
			
			return ResponseEntity.status(HttpStatus.CREATED).body("User added successfully.");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error adding user.");
		}
	}
	
	@GetMapping("/users")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> getAllUsers(){
		try {
			List<User> users = userService.getAllUsers();
			if (users.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No users found.");
			}
			
			List<FindUserDTO> findUserDTO = users.stream()
					.map(user -> new FindUserDTO(user.getId(), user.getUsername(), user.getName(), user.getEmail()))
		            .collect(Collectors.toList());
			
			return ResponseEntity.status(HttpStatus.OK).body(findUserDTO);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}
	
	@GetMapping("/users/{userId}/followers")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> getFollowersData(@PathVariable int userId){
		try {
			Map<String, Integer> followersData = userFollowerService.getFollowersData(userId);
            return ResponseEntity.status(HttpStatus.OK).body(followersData);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}
	
	@GetMapping("/users/{userId}/publications")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> getPublicationsData(@PathVariable int userId){
		try {
			List<Publication> publications = publicationService.getUserPublications(userId);
            if (publications.isEmpty()) {
                return ResponseEntity.status(HttpStatus.OK).body(Collections.emptyList());
            }
            return ResponseEntity.status(HttpStatus.OK).body(publications);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}
	
	@GetMapping("/users/{userId}")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> getUserProfile(@PathVariable int userId) {
		try {
			User user = userService.getUserById(userId);
			if (user == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
			}
			
			// Создаем DTO для профиля пользователя
			Map<String, Object> profileData = new HashMap<>();
			profileData.put("id", user.getId());
			profileData.put("username", user.getUsername());
			profileData.put("name", user.getName());
			profileData.put("email", user.getEmail());
			profileData.put("startDate", user.getStartDate());
			profileData.put("enabled", user.isEnabled());
			profileData.put("publisher", user.isPublisher());
			profileData.put("userType", user.getUserType().getType());
			
			// Получаем количество подписчиков и подписок
			Map<String, Integer> followersData = userFollowerService.getFollowersData(userId);
			profileData.put("followersCount", followersData.get("followersCount"));
			profileData.put("followingCount", followersData.get("followingCount"));
			
			// Получаем публикации пользователя
			List<Publication> publications = publicationService.getUserPublications(userId);
			profileData.put("publicationsCount", publications.size());
			
			return ResponseEntity.status(HttpStatus.OK).body(profileData);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}
	
	@PutMapping("/users/update")
	@CrossOrigin(origins = "*")
	public ResponseEntity<?> updateUser(@RequestBody UserUpdateDTO userUpdateDTO) {
		try {
			User user = userService.getUserById(userUpdateDTO.getId());
			if (user == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
			}
			
			// Проверяем, нужно ли обновить пароль
			if (userUpdateDTO.getOldPassword() != null && userUpdateDTO.getNewPassword() != null) {
				// Проверяем, что старый пароль верный
				if (!user.getPassword().equals(userUpdateDTO.getOldPassword())) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Current password is incorrect.");
				}
				user.setPassword(userUpdateDTO.getNewPassword());
			}
			
			// Обновляем остальные данные
			if (userUpdateDTO.getName() != null) {
				user.setName(userUpdateDTO.getName());
			}
			if (userUpdateDTO.getUsername() != null) {
				user.setUsername(userUpdateDTO.getUsername());
			}
			if (userUpdateDTO.getEmail() != null) {
				user.setEmail(userUpdateDTO.getEmail());
			}
			
			userService.updateUser(user);
			
			// Возвращаем обновленного пользователя без пароля
			user.setPassword("");
			return ResponseEntity.status(HttpStatus.OK).body(user);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error updating user: " + e.getMessage());
		}
	}
}
