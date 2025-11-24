package neon.restcontroller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Date;
import java.util.HashMap;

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

import neon.model.entities.Comment;
import neon.model.entities.LikedComment;
import neon.model.entities.Publication;
import neon.model.entities.User;
import neon.model.entities.dto.CommentDTO;
import neon.model.service.CommentService;
import neon.model.service.LikedCommentService;
import neon.model.service.PublicationService;
import neon.model.service.UserService;

@RestController
@CrossOrigin(origins = "*")
public class CommentRestController {
	
	@Autowired
	private CommentService commentService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private PublicationService publicationService;
	
	@Autowired
	private LikedCommentService likedCommentService;
	
	@GetMapping("/comments/{idPublication}")
	public ResponseEntity<?> getCommentsByPublication(@PathVariable int idPublication,@RequestParam int iduser){
		try {
	        List<Comment> comments = commentService.getCommentsByPublication(idPublication);
	        
	        List<LikedComment> likedComments = likedCommentService.getLikedComment(iduser);
	        
	        List<Integer> likedCommentsIds = likedComments.stream()
					.map(likedComment -> likedComment.getComment().getId()).collect(Collectors.toList());
	        
	        List<LikedComment> likedCommentsList = likedComments.stream()
					.filter(likedComment -> likedCommentsIds.contains(likedComment.getComment().getId()))
					.collect(Collectors.toList());
	        
	        Map<String, Object> response = new HashMap<>();
			response.put("comments", comments);
			response.put("likedComments", likedCommentsList);
			
	        return ResponseEntity.status(HttpStatus.OK).body(response);
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
	    }
	}
	
	@PostMapping("/comments/add/{idPublication}")
	public ResponseEntity<String> addComment(@PathVariable int idPublication, @RequestBody CommentDTO  commentDTO, @RequestParam int iduser) {
		try {
			User user = userService.findById(iduser);
			Publication publication = publicationService.getPublicationById(idPublication);
			Comment comment = new Comment();
			comment.setComment(commentDTO.getComment());
			comment.setCommentDate(new Date());
			comment.setFeedback(0);
			comment.setUser(user);
			comment.setPublication(publication);
			
			commentService.addComment(comment);
			
			return ResponseEntity.status(HttpStatus.CREATED).body("Comment added successfully.");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error adding comment.");
		}
	}
	
	@PutMapping("/comments/{commentId}/like")
	public ResponseEntity<String> likeComment(@PathVariable int commentId, @RequestBody Map<String, Integer> requestBody){
		int userId = requestBody.get("userId");
		try {
			LikedComment existingComment = likedCommentService.getLikeByCommentAndUser(commentId, userId);
			
			if (existingComment!=null) {
				likedCommentService.removeLike(existingComment);
				commentService.updateFeedback(commentId, -1);
				return ResponseEntity.status(HttpStatus.OK).body("Like removed");
			} else {
				likedCommentService.addLike(commentId, userId);
				commentService.updateFeedback(commentId, 1);
				return ResponseEntity.status(HttpStatus.OK).body("Like added");
			}
			
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
		}
	}
	
	@DeleteMapping("/comments/delete/{commentId}")
	private ResponseEntity<String> deleteComment(@PathVariable int commentId) {
		try {
			commentService.deleteComment(commentId);
			return ResponseEntity.status(HttpStatus.OK).body("Comment successfully deleted.");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error deleting comment.");
		}
	}


}
