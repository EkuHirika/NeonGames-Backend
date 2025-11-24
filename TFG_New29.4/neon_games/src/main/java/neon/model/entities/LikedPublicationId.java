package neon.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class LikedPublicationId implements Serializable{
	
	private static final long serialVersionUID = 1L;

    private int user;
    private int publication;

    public LikedPublicationId() {
    }

    public LikedPublicationId(int user, int publication) {
        this.user = user;
        this.publication = publication;
    }

    public int getUser() {
        return user;
    }

    public void setUser(int user) {
        this.user = user;
    }

    public int getPublication() {
        return publication;
    }

    public void setPublication(int publication) {
        this.publication = publication;
    }

	@Override
	public int hashCode() {
		return Objects.hash(publication, user);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof LikedPublicationId)) {
			return false;
		}
		LikedPublicationId other = (LikedPublicationId) obj;
		return publication == other.publication && user == other.user;
	}

}
