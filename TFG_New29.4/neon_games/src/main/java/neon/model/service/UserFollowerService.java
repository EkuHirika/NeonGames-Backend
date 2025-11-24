package neon.model.service;

import java.util.Map;

public interface UserFollowerService {

	Map<String, Integer> getFollowersData(int userId);

}
