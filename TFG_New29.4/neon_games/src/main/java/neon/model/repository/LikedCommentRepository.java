package neon.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import neon.model.entities.LikedComment;
import neon.model.entities.LikedCommentId;

public interface LikedCommentRepository extends JpaRepository<LikedComment, LikedCommentId>{

	@Query("from LikedComment l where l.user.id = ?1")
	List<LikedComment> findByUser(int iduser);

	@Query("from LikedComment l where l.user.id = ?2 and l.comment.id = ?1")
	LikedComment getLikeByCommentAndUser(int commentId, int userId);

}
