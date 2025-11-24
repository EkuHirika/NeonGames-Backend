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
@Table(name = "LikedComments")
@IdClass(LikedCommentId.class)
public class LikedComment implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
    @ManyToOne
    @JoinColumn(name = "id_user", referencedColumnName = "id")
    private User user;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_comment", referencedColumnName = "id")
    private Comment comment;

	public LikedComment() {
	}

	public LikedComment(User user, Comment comment) {
		super();
		this.user = user;
		this.comment = comment;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Comment getComment() {
		return comment;
	}

	public void setComment(Comment comment) {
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
		if (!(obj instanceof LikedComment)) {
			return false;
		}
		LikedComment other = (LikedComment) obj;
		return Objects.equals(comment, other.comment) && Objects.equals(user, other.user);
	}

	@Override
	public String toString() {
		return "LikedComments [user=" + user + ", comment=" + comment + "]";
	}

}
