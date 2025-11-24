package neon.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import neon.model.entities.UserType;

public interface UserTypeRepository extends JpaRepository<UserType, Integer>{

}
