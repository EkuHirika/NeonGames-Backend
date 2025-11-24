package neon.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import neon.model.entities.Publication;
import neon.model.entities.PublicationType;

public interface PublicationRepository extends JpaRepository<Publication, Integer>{
	
	@Query("SELECT p FROM Publication p " +
		       "LEFT JOIN FETCH p.categories c " +
		       "WHERE p.publicationType = ?1 " +
		       "ORDER BY p.publicationDate DESC")
	List<Publication> getAllPublications(PublicationType publicationType);

	@Query("from Publication p join p.categories c where lower(c.name) like lower(concat('%', ?1, '%')) and p.publicationType = ?2 order by p.publicationDate desc")
	List<Publication> searchPublicationsByCategory(String query, PublicationType publicationType);

	@Query("from Publication p where p.title like concat('%', ?1, '%') and p.publicationType = ?2 order by p.publicationDate desc")
	List<Publication> searchPublicationsByTitle(String query, PublicationType publicationType);

	@Query("from Publication p where lower(p.description) like lower(concat('%', ?1, '%')) and p.publicationType = ?2 order by p.publicationDate desc")
	List<Publication> searchPublicationsByDescription(String query, PublicationType publicationType);

	@Query("from Publication p where lower(p.user.username) like lower(concat('%', ?1, '%')) and p.publicationType = ?2 order by p.publicationDate desc")
	List<Publication> searchPublicationsByUser(String query, PublicationType publicationType);

	@Query("from Publication p where p.user.id = ?1")
	List<Publication> findByUserId(int userId);


}
