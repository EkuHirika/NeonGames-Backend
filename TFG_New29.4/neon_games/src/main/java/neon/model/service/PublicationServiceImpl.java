package neon.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.Publication;
import neon.model.entities.PublicationType;
import neon.model.repository.PublicationRepository;

@Service
public class PublicationServiceImpl implements PublicationService{
	
	@Autowired
	private PublicationRepository publicationRepository;
	
	@Override
	public List<Publication> getAllPublications(PublicationType publicationType) {
		return publicationRepository.getAllPublications(publicationType);
	}
	
	@Override
	public void addPublication(Publication publication) {
		try {
			publicationRepository.save(publication);
		} catch (Exception e) {
			throw new RuntimeException("Error adding post.");
		}
	}

	@Override
	public void deletePublication(int id) {
		try {
			if (publicationRepository.existsById(id)) {
				publicationRepository.deleteById(id);
			} else {
				throw new RuntimeException("Publication does not exist.");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error deleting post." );
		}
	}

	@Override
	public void updatePublication(Publication publication) {
		try {  
			if (publicationRepository.existsById(publication.getId())) {
				System.out.println(publication.toString());
				publicationRepository.save(publication);
			} else {
				throw new RuntimeException("Publication does not exist.");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error updating post.");
		}
	}

	@Override
	public List<Publication> searchPublicationsByCategory(String query, PublicationType publicationType) {
		List<Publication> publications = publicationRepository.searchPublicationsByCategory(query, publicationType);
		return publications;
	}
	
	@Override
	public List<Publication> searchPublicationsByTitle(String query, PublicationType publicationType) {
		List<Publication> publications = publicationRepository.searchPublicationsByTitle(query, publicationType);
		return publications;
	}
	
	@Override
	public List<Publication> searchPublicationsByDescription(String query, PublicationType publicationType) {
		List<Publication> publications = publicationRepository.searchPublicationsByDescription(query, publicationType);
		return publications;
	}
	
	@Override
	public List<Publication> searchPublicationsByUser(String query, PublicationType publicationType) {
		List<Publication> publications = publicationRepository.searchPublicationsByUser(query, publicationType);
		return publications;
	}

	@Override
	public Publication getPublicationById(int id) {
		try {
			if (publicationRepository.existsById(id)) {
				return publicationRepository.findById(id).orElse(null);
			}else {
				throw new RuntimeException("Publication does not exist.");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error finding post." );
		}
	}

	@Override
	public void updateFeedback(int pubId, int feedback) {
		try {
            Publication publication = publicationRepository.findById(pubId).orElse(null);
            publication.setFeedback(publication.getFeedback() + feedback);

            publicationRepository.save(publication);
        } catch (Exception e) {
            throw new RuntimeException("Error updating feedback: " + e.getMessage());
        }	
	}

	@Override
	public void updateBookmark(int pubId, int bookmark) {
		try {
			Publication publication = publicationRepository.findById(pubId).orElse(null);
            publication.setBookmark(publication.getBookmark() + bookmark);

            publicationRepository.save(publication);
		} catch (Exception e) {
			throw new RuntimeException("Error updating bookmark: " + e.getMessage());
		}
	}

	@Override
	public List<Publication> getUserPublications(int userId) {
		return publicationRepository.findByUserId(userId);
	}
	
	

}
