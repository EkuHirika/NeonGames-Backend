package neon.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import neon.model.entities.UserFollower;
import neon.model.entities.UserFollowerId;

public interface UserFollowerRepository extends JpaRepository<UserFollower, UserFollowerId>{

	int countByFollower_Id(int userId);

	int countByUser_Id(int userId);

}
