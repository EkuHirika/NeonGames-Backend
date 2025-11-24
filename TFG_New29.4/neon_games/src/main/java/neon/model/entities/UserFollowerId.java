package neon.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class UserFollowerId implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private int user;
    private int follower;
    
	public UserFollowerId() {
	}

	public UserFollowerId(int user, int follower) {
		super();
		this.user = user;
		this.follower = follower;
	}

	public int getUser() {
		return user;
	}

	public void setUser(int user) {
		this.user = user;
	}

	public int getFollower() {
		return follower;
	}

	public void setFollower(int follower) {
		this.follower = follower;
	}

	@Override
	public int hashCode() {
		return Objects.hash(follower, user);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof UserFollowerId)) {
			return false;
		}
		UserFollowerId other = (UserFollowerId) obj;
		return follower == other.follower && user == other.user;
	}

}
