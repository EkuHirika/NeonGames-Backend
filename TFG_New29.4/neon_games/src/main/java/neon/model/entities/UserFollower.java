package neon.model.entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="UserFollower")
@IdClass(UserFollowerId.class)
public class UserFollower implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id
    @ManyToOne
    @JoinColumn(name = "id_user", referencedColumnName = "id")
    private User user; 

    @Id
    @ManyToOne
    @JoinColumn(name = "id_follows", referencedColumnName = "id")
    private User follower;

	public UserFollower() {
	}

	public UserFollower(User user, User follower) {
		super();
		this.user = user;
		this.follower = follower;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public User getFollower() {
		return follower;
	}

	public void setFollower(User follower) {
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
		if (!(obj instanceof UserFollower)) {
			return false;
		}
		UserFollower other = (UserFollower) obj;
		return Objects.equals(follower, other.follower) && Objects.equals(user, other.user);
	}

	@Override
	public String toString() {
		return "UserFollower [user=" + user + ", follower=" + follower + "]";
	} 
    
}
