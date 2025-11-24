package neon.model.service;

import java.util.List;

import neon.model.entities.LikedPublication;

public interface LikedPublicationService {

	List<LikedPublication> getLikedPublication(int iduser, int type);

	LikedPublication getLikeByPublicationAndUser(int pubId, int userId);

	void addLike(int pubId, int userId);

	void removeLike(LikedPublication existingLike);
}
