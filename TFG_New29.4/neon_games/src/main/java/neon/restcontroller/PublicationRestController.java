package neon.restcontroller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import neon.model.entities.Category;
import neon.model.entities.LikedPublication;
import neon.model.entities.Publication;
import neon.model.entities.PublicationType;
import neon.model.entities.SavedPublication;
import neon.model.entities.dto.PublicationDTO;
import neon.model.service.CategoryService;
import neon.model.service.LikedPublicationService;
import neon.model.service.PublicationService;
import neon.model.service.PublicationTypeService;
import neon.model.service.SavedPublicationService;
import neon.model.service.UserService;

@RestController
@CrossOrigin(origins = "*")
public class PublicationRestController {

	@Autowired
	private PublicationService publicationService;

	@Autowired
	private UserService userService;

	@Autowired
	private CategoryService categoryService;

	@Autowired
	private PublicationTypeService publicationTypeService;

	@Autowired
	private LikedPublicationService likedPublicationService;

	@Autowired
	private SavedPublicationService savedPublicationService;

	public PublicationType getType(int publicationType) {
		return publicationTypeService.getType(publicationType);
	}

	@PostMapping("/publications")
	public ResponseEntity<?> getAllPublications(@RequestBody Map<String, Integer> requestBody) {
		return getPublicationsResponse(requestBody.get("iduser"), 2);
	}

	@PostMapping("/news")
	public ResponseEntity<?> getAllNews(@RequestBody Map<String, Integer> requestBody) {
		return getPublicationsResponse(requestBody.get("iduser"), 1);
	}

	private ResponseEntity<?> getPublicationsResponse(int iduser, int type) {
		try {
			List<Publication> publications = publicationService.getAllPublications(getType(type));

			List<LikedPublication> likedPublications = new ArrayList<>();
			List<SavedPublication> savedPublications = new ArrayList<>();

			if (iduser != 0) {
			    likedPublications = likedPublicationService.getLikedPublication(iduser, type);
			    savedPublications = savedPublicationService.getSavedPublication(iduser, type);
			}
			
			List<Integer> likedPublicationIds = likedPublications.stream()
					.map(likedPublication -> likedPublication.getPublication().getId()).collect(Collectors.toList());
			List<Integer> savedPublicationIds = savedPublications.stream()
					.map(savedPublication -> savedPublication.getPublication().getId()).collect(Collectors.toList());

			List<LikedPublication> likedPublicationsList = likedPublications.stream()
					.filter(likedPublication -> likedPublicationIds.contains(likedPublication.getPublication().getId()))
					.collect(Collectors.toList());
			List<SavedPublication> savedPublicationsList = savedPublications.stream()
					.filter(savedPublication -> savedPublicationIds.contains(savedPublication.getPublication().getId()))
					.collect(Collectors.toList());

			Map<String, Object> response = new HashMap<>();
			response.put("publications", publications);
			response.put("likedPublications", likedPublicationsList);
			response.put("savedPublications", savedPublicationsList);

			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}

	@PostMapping("/publications/add/{id}")
	public ResponseEntity<String> addPublication(@PathVariable int id, @RequestBody PublicationDTO publicationDTO) {
		return addPublicationResponse(id, publicationDTO, 2);
	}

	@PostMapping("/news/add/{id}")
	public ResponseEntity<String> addNews(@PathVariable int id, @RequestBody PublicationDTO publicationDTO) {
		return addPublicationResponse(id, publicationDTO, 1);
	}

	private ResponseEntity<String> addPublicationResponse(int id, PublicationDTO publicationDTO, int type) {
		try {

			Publication publication = new Publication();
			publication.setTitle(publicationDTO.getTitle());
			publication.setDescription(publicationDTO.getDescription());

			Set<Category> categories = new HashSet<>();
			for (String categoryName : publicationDTO.getCategories()) {
				Category category = categoryService.findByName(categoryName);
				if (category != null) {
					categories.add(category);
				}
			}
			publication.setCategories(categories);

			publication.setPublicationDate(new Date());
			publication.setEnabled(true);
			publication.setFeedback(0);
			publication.setBookmark(0);
			publication.setUser(userService.findById(id));
			publication.setPublicationType(getType(type));

			publicationService.addPublication(publication);

			return ResponseEntity.status(HttpStatus.CREATED).body("Post added successfully.");
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error adding post.");
		}
	}

	@DeleteMapping("/publications/delete/{id}")
	public ResponseEntity<String> deletePublication(@PathVariable int id) {
		return deletePublicationResponse(id);
	}

	@DeleteMapping("/news/delete/{id}")
	public ResponseEntity<String> deleteNews(@PathVariable int id) {
		return deletePublicationResponse(id);
	}

	private ResponseEntity<String> deletePublicationResponse(int id) {
		try {
			publicationService.deletePublication(id);
			return ResponseEntity.status(HttpStatus.OK).body("Post successfully deleted.");
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error deleting post.");
		}
	}

	@PutMapping("/publications/update/{id}")
	public ResponseEntity<String> updatePublication(@PathVariable int id, @RequestBody PublicationDTO publicationDTO) {
		return updatePublicationResponse(id, publicationDTO);
	}

	@PutMapping("/news/update/{id}")
	public ResponseEntity<String> updateNews(@PathVariable int id, @RequestBody PublicationDTO publicationDTO) {
		return updatePublicationResponse(id, publicationDTO);
	}

	private ResponseEntity<String> updatePublicationResponse(int id, PublicationDTO publicationDTO) {
		try {
			Publication publication = publicationService.getPublicationById(id);
			if (publication == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Publication not found.");
			}
			publication.setTitle(publicationDTO.getTitle());
			publication.setDescription(publicationDTO.getDescription());
			publicationService.updatePublication(publication);
			return ResponseEntity.status(HttpStatus.OK).body("Post successfully updated.");
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error updating post.");
		}
	}

	@GetMapping("/publications/search")
	public ResponseEntity<?> searchPublications(@RequestParam(required = false) String query,
			@RequestParam int iduser) {
		return searchPublicationsResponse(query, getType(2), iduser);
	}

	@GetMapping("/news/search")
	public ResponseEntity<?> searchNews(@RequestParam(required = false) String query, @RequestParam int iduser) {
		return searchPublicationsResponse(query, getType(1), iduser);
	}

	private ResponseEntity<?> searchPublicationsResponse(String query, PublicationType publicationType, int iduser) {
		try {
			List<Publication> byCategory = publicationService.searchPublicationsByCategory(query, publicationType);
			List<Publication> byTitle = publicationService.searchPublicationsByTitle(query, publicationType);
			List<Publication> byDescription = publicationService.searchPublicationsByDescription(query,
					publicationType);
			List<Publication> byUser = publicationService.searchPublicationsByUser(query, publicationType);

			// Obtener publicaciones con like y save del usuario actual
			
			List<LikedPublication> likedPublications = new ArrayList<>();
			List<SavedPublication> savedPublications = new ArrayList<>();

			if (iduser != 0) {
			    likedPublications = likedPublicationService.getLikedPublication(iduser, publicationType.getId());
			    savedPublications = savedPublicationService.getSavedPublication(iduser, publicationType.getId());
			}

			List<Integer> likedPublicationIds = likedPublications.stream()
					.map(likedPublication -> likedPublication.getPublication().getId()).collect(Collectors.toList());
			List<Integer> savedPublicationIds = savedPublications.stream()
					.map(savedPublication -> savedPublication.getPublication().getId()).collect(Collectors.toList());

			// Crear listas finales con marcadores de liked y saved
			List<Map<String, Object>> finalResults = new ArrayList<>();

			List<Publication> allResults = Stream.of(byCategory, byTitle, byDescription, byUser).flatMap(List::stream)
					.distinct().collect(Collectors.toList());

			for (Publication publication : allResults) {
				Map<String, Object> publicationMap = new HashMap<>();
				publicationMap.put("publication", publication);
				publicationMap.put("isLiked", likedPublicationIds.contains(publication.getId()));
				publicationMap.put("isSaved", savedPublicationIds.contains(publication.getId()));
				finalResults.add(publicationMap);
			}

			if (finalResults.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body("No publications found for the given criteria.");
			}

			return ResponseEntity.status(HttpStatus.OK).body(finalResults);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}

	@GetMapping("/publications/{id}")
	public ResponseEntity<?> getPublicationDetails(@PathVariable int id, @RequestParam int iduser) {
		return getPublicationDetailsResponse(iduser, id);
	}

	@GetMapping("/news/{id}")
	public ResponseEntity<?> getNewsDetails(@PathVariable int id, @RequestParam int iduser) {
		return getPublicationDetailsResponse(iduser, id);
	}

	private ResponseEntity<?> getPublicationDetailsResponse(int iduser, int id) {
		try {
			Publication publication = publicationService.getPublicationById(id);

			boolean isLiked = likedPublicationService.getLikeByPublicationAndUser(id, iduser) != null;
			boolean isSaved = savedPublicationService.getSaveByPublicationAndUser(id, iduser) != null;

			Map<String, Object> response = new HashMap<>();
			response.put("publication", publication);
			response.put("liked", isLiked);
			response.put("saved", isSaved);

			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}

	@PutMapping("/publications/{pubId}/like")
	public ResponseEntity<String> likedPublication(@PathVariable int pubId,
			@RequestBody Map<String, Integer> requestBody) {
		return toggleLike(pubId, requestBody);
	}

	@PutMapping("/news/{pubId}/like")
	public ResponseEntity<String> likedNews(@PathVariable int pubId, @RequestBody Map<String, Integer> requestBody) {
		return toggleLike(pubId, requestBody);
	}

	private ResponseEntity<String> toggleLike(int pubId, Map<String, Integer> requestBody) {
		int userId = requestBody.get("userId");

		try {
			// Verificamos si ya existe un "like" para la publicación/noticia y el usuario
			LikedPublication existingLike = likedPublicationService.getLikeByPublicationAndUser(pubId, userId);

			if (existingLike != null) {
				// Si existe el "like", lo eliminamos y actualizamos el feedback
				likedPublicationService.removeLike(existingLike);
				publicationService.updateFeedback(pubId, -1);
				return ResponseEntity.status(HttpStatus.OK).body("Like removed");
			} else {
				// Si no existe el "like", lo agregamos y actualizamos el feedback
				likedPublicationService.addLike(pubId, userId);
				publicationService.updateFeedback(pubId, 1);
				return ResponseEntity.status(HttpStatus.OK).body("Like added");
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}

	@PutMapping("/publications/{pubId}/save")
	public ResponseEntity<String> savedPublication(@PathVariable int pubId,
			@RequestBody Map<String, Integer> requestBody) {
		return toggleSave(pubId, requestBody);
	}

	@PutMapping("/news/{pubId}/save")
	public ResponseEntity<String> saveddNews(@PathVariable int pubId, @RequestBody Map<String, Integer> requestBody) {
		return toggleSave(pubId, requestBody);
	}

	private ResponseEntity<String> toggleSave(int pubId, Map<String, Integer> requestBody) {
		int userId = requestBody.get("userId");

		try {
			// Verificamos si ya existe un "save" para la publicación/noticia y el usuario
			SavedPublication existingSave = savedPublicationService.getSaveByPublicationAndUser(pubId, userId);

			if (existingSave != null) {
				// Si existe el "like", lo eliminamos y actualizamos el feedback
				savedPublicationService.removeSave(existingSave);
				publicationService.updateBookmark(pubId, -1);
				return ResponseEntity.status(HttpStatus.OK).body("Bookmark removed");
			} else {
				// Si no existe el "like", lo agregamos y actualizamos el feedback
				savedPublicationService.addSave(pubId, userId);
				publicationService.updateBookmark(pubId, 1);
				return ResponseEntity.status(HttpStatus.OK).body("Bookmark added");
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}

	@GetMapping("/publications/category")
	public ResponseEntity<?> searchPublicationsCategory(@RequestParam(required = false) String category,
			@RequestParam int iduser) {
		return searchPublicationsCategoryResponse(category, getType(2), iduser);
	}

	@GetMapping("/news/category")
	public ResponseEntity<?> searchNewsCategory(@RequestParam(required = false) String category,
			@RequestParam int iduser) {
		return searchPublicationsCategoryResponse(category, getType(1), iduser);
	}

	private ResponseEntity<?> searchPublicationsCategoryResponse(String category, PublicationType publicationType,
			int iduser) {
		try {
			List<Publication> publicationCategory = publicationService.searchPublicationsByCategory(category, publicationType);
			
			List<LikedPublication> likedPublications = new ArrayList<>();
			List<SavedPublication> savedPublications = new ArrayList<>();

			if (iduser != 0) {
			    likedPublications = likedPublicationService.getLikedPublication(iduser, publicationType.getId());
			    savedPublications = savedPublicationService.getSavedPublication(iduser, publicationType.getId());
			}

			List<Integer> likedPublicationIds = likedPublications.stream()
					.map(likedPublication -> likedPublication.getPublication().getId()).collect(Collectors.toList());
			List<Integer> savedPublicationIds = savedPublications.stream()
					.map(savedPublication -> savedPublication.getPublication().getId()).collect(Collectors.toList());
			
			List<LikedPublication> likedPublicationsList = likedPublications.stream()
					.filter(likedPublication -> likedPublicationIds.contains(likedPublication.getPublication().getId()))
					.collect(Collectors.toList());
			List<SavedPublication> savedPublicationsList = savedPublications.stream()
					.filter(savedPublication -> savedPublicationIds.contains(savedPublication.getPublication().getId()))
					.collect(Collectors.toList());			

			Map<String, Object> response = new HashMap<>();
			response.put("publications", publicationCategory);
			response.put("likedPublications", likedPublicationsList);
			response.put("savedPublications", savedPublicationsList);

			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}

}
