package neon.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class LikedCommentId implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private int user;
    private int comment;

    public LikedCommentId() {
    }

    public LikedCommentId(int user, int comment) {
        this.user = user;
        this.comment = comment;
    }

    public int getUser() {
        return user;
    }

    public void setUser(int user) {
        this.user = user;
    }
    
	public int getComment() {
		return comment;
	}

	public void setComment(int comment) {
		this.comment = comment;
	}

	@Override
	public int hashCode() {
		return Objects.hash(comment, user);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof LikedCommentId)) {
			return false;
		}
		LikedCommentId other = (LikedCommentId) obj;
		return comment == other.comment && user == other.user;
	}

}
