package neon.model.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.repository.UserFollowerRepository;

@Service
public class UserFollowerServiceImpl implements UserFollowerService{
	
	@Autowired
	private UserFollowerRepository userFollowerRepository;

	@Override
	public Map<String, Integer> getFollowersData(int userId) {
		int followersCount = userFollowerRepository.countByFollower_Id(userId);
		int followingCount = userFollowerRepository.countByUser_Id(userId);
		
		 System.out.println("Followers count for user " + userId + ": " + followersCount);
		 System.out.println("Following count for user " + userId + ": " + followingCount);
		
		Map<String, Integer> followersData = new HashMap<>();
        followersData.put("followersCount", followersCount);
        followersData.put("followingCount", followingCount);
        
		return followersData;
	}

}
