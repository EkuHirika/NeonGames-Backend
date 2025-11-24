package neon.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import neon.model.entities.LikedPublication;
import neon.model.entities.LikedPublicationId;

public interface LikedPublicationRepository extends JpaRepository<LikedPublication, LikedPublicationId>{

	@Query("from LikedPublication l where l.user.id = ?1 and l.publication.publicationType.id = ?2")
	List<LikedPublication> findByUserId(int iduser, int type);

	@Query("from LikedPublication l where l.user.id = ?2 and l.publication.id = ?1")
	LikedPublication getLikeByPublicationAndUser(int pubId, int userId);

}
