package neon.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import neon.model.entities.SavedPublication;
import neon.model.entities.SavedPublicationId;

public interface SavedPublicationRepository extends JpaRepository<SavedPublication, SavedPublicationId>{
	
	@Query("from SavedPublication s where s.user.id = ?1 and s.publication.publicationType.id = ?2")
	List<SavedPublication> findByUserId(int iduser, int type);

	@Query("from SavedPublication s where s.user.id = ?2 and s.publication.id = ?1")
	SavedPublication getSaveByPublicationAndUser(int pubId, int userId);

}
