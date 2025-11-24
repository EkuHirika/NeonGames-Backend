package neon.model.service;

import java.util.List;

import neon.model.entities.LikedComment;

public interface LikedCommentService {

	List<LikedComment> getLikedComment(int iduser);

	LikedComment getLikeByCommentAndUser(int commentId, int userId);
	
	void addLike(int commentId, int userId);

	void removeLike(LikedComment existingComment);

}
