package neon.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.LikedComment;
import neon.model.repository.CommentRepository;
import neon.model.repository.LikedCommentRepository;
import neon.model.repository.UserRepository;

@Service
public class LikedCommentServiceImpl implements LikedCommentService{
	
	@Autowired
	private LikedCommentRepository likedCommentRepository;
	
	@Autowired
	private CommentRepository commentRepository;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public List<LikedComment> getLikedComment(int iduser) {
		return likedCommentRepository.findByUser(iduser);
	}

	@Override
	public LikedComment getLikeByCommentAndUser(int commentId, int userId) {
		return likedCommentRepository.getLikeByCommentAndUser(commentId, userId);
	}
	
	@Override
	public void addLike(int commentId, int userId) {
		LikedComment likedComment = new LikedComment();
		likedComment.setComment(commentRepository.findById(commentId).orElse(null));
		likedComment.setUser(userRepository.findById(userId).orElse(null));
		
		likedCommentRepository.save(likedComment);
	}

	@Override
	public void removeLike(LikedComment existingComment) {
		likedCommentRepository.delete(existingComment);
	}

}
