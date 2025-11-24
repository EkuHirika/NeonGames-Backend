package neon.model.service;

import java.util.List;

import neon.model.entities.Publication;
import neon.model.entities.PublicationType;

public interface PublicationService {
	
	List<Publication> getAllPublications(PublicationType publicationType);
	void addPublication(Publication publication);
	void deletePublication(int id);
	void updatePublication(Publication publication);
	List<Publication> searchPublicationsByCategory(String category, PublicationType publicationType);
	List<Publication> searchPublicationsByTitle(String query, PublicationType publicationType);
	List<Publication> searchPublicationsByDescription(String query, PublicationType publicationType);
	List<Publication> searchPublicationsByUser(String query, PublicationType publicationType);
	Publication getPublicationById(int id);
	void updateFeedback(int pubId, int feedback);
	void updateBookmark(int pubId, int feedback);
	List<Publication> getUserPublications(int userId);
	
}
