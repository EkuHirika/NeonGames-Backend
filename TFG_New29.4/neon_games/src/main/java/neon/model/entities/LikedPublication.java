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
@Table(name = "LikedPublications")
@IdClass(LikedPublicationId.class)
public class LikedPublication implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_user", referencedColumnName = "id")
    private User user;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_publication", referencedColumnName = "id")
    private Publication publication;

    public LikedPublication() {
    }

    public LikedPublication(User user, Publication publication) {
        this.user = user;
        this.publication = publication;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Publication getPublication() {
        return publication;
    }

    public void setPublication(Publication publication) {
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
		if (!(obj instanceof LikedPublication)) {
			return false;
		}
		LikedPublication other = (LikedPublication) obj;
		return Objects.equals(publication, other.publication) && Objects.equals(user, other.user);
	}

	@Override
    public String toString() {
        return "LikedPublication [user=" + user + ", publication=" + publication + "]";
    }
}