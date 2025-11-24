package neon.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import neon.model.entities.Comment;
import neon.model.entities.Publication;

public interface CommentRepository extends JpaRepository<Comment, Integer>{

	@Query("from Comment c where c.publication = ?1 ORDER BY c.commentDate DESC")
	List<Comment> getCommentsByPublication(Publication publication);


}
