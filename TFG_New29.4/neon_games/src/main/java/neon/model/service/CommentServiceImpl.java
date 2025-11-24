package neon.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.Comment;
import neon.model.entities.Publication;
import neon.model.repository.CommentRepository;
import neon.model.repository.PublicationRepository;

@Service
public class CommentServiceImpl implements CommentService{
	
	@Autowired
	private CommentRepository commentRepository;
	
	@Autowired
	private PublicationRepository publicationRepository;

	@Override
	public List<Comment> getCommentsByPublication(int idPublication) {
		Publication publication = publicationRepository.findById(idPublication).orElse(null);
		List<Comment> comments = commentRepository.getCommentsByPublication(publication);
		return comments != null ? comments : new ArrayList<>();
	}

	@Override
	public void addComment(Comment comment) {
		try {
			commentRepository.save(comment);
		} catch (Exception e) {
			throw new RuntimeException("Error adding post.");
		}
		
	}

	@Override
	public void updateFeedback(int commentId, int feedback) {
		try {
			Comment comment = commentRepository.findById(commentId).orElse(null);
			comment.setFeedback(comment.getFeedback() + feedback);
			
			commentRepository.save(comment);
		} catch (Exception e) {
			throw new RuntimeException("Error updating feedback: " + e.getMessage());
		}
	}

	@Override
	public void deleteComment(int id) {
		try {
			if (commentRepository.existsById(id)) {
				commentRepository.deleteById(id);
			} else {
				throw new RuntimeException("Comment does not exist.");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error deleting comment." );
		}
		
	}

}
