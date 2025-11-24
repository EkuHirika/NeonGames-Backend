package neon.model.service;

import java.util.List;

import neon.model.entities.Comment;

public interface CommentService {
	
	List<Comment> getCommentsByPublication(int idPublication);
	void addComment(Comment comment);
	void updateFeedback(int commentId, int feedback);
	void deleteComment(int id);

}
