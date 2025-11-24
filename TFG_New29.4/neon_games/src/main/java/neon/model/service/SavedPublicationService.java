package neon.model.service;

import java.util.List;

import neon.model.entities.SavedPublication;

public interface SavedPublicationService {

	List<SavedPublication> getSavedPublication(int iduser, int type);
	
	SavedPublication getSaveByPublicationAndUser(int pubId, int userId);

	void addSave(int pubId, int userId);

	void removeSave(SavedPublication existingSave);
}
