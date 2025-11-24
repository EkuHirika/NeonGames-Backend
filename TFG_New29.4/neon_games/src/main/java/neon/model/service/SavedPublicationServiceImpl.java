package neon.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.SavedPublication;
import neon.model.repository.PublicationRepository;
import neon.model.repository.SavedPublicationRepository;
import neon.model.repository.UserRepository;

@Service
public class SavedPublicationServiceImpl implements SavedPublicationService{

	@Autowired
	private SavedPublicationRepository savedPublicationRepository;
	
	@Autowired
	private PublicationRepository publicationRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public List<SavedPublication> getSavedPublication(int iduser, int type) {
		return savedPublicationRepository.findByUserId(iduser, type);
	}

	@Override
	public SavedPublication getSaveByPublicationAndUser(int pubId, int userId) {
		return savedPublicationRepository.getSaveByPublicationAndUser(pubId, userId);
	}

	@Override
	public void addSave(int pubId, int userId) {
		SavedPublication savedPublication = new SavedPublication();
		savedPublication.setPublication(publicationRepository.findById(pubId).orElse(null));
		savedPublication.setUser(userRepository.findById(userId).orElse(null));
		
		savedPublicationRepository.save(savedPublication);
	}

	@Override
	public void removeSave(SavedPublication existingSave) {
		savedPublicationRepository.delete(existingSave);
	}

}
