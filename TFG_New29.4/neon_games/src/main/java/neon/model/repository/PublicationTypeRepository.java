package neon.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import neon.model.entities.PublicationType;

public interface PublicationTypeRepository extends JpaRepository<PublicationType, Integer>{

}
