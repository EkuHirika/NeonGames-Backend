package neon.model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="Publications")
public class Publication implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String title;
	private String description;
	@JsonFormat(pattern = "yyyy-MM-dd")
	@Temporal(TemporalType.DATE)
	@Column(name = "publication_date")
	private Date publicationDate;
	private boolean enabled;
	private int feedback;
	private int bookmark;
	@ManyToOne
	@JoinColumn(name = "id_user", referencedColumnName = "id")
	private User user;
	@ManyToOne
	@JoinColumn(name = "id_publication_type", referencedColumnName = "id")
	private PublicationType publicationType;
	@ManyToMany
	@JoinTable(
			name = "Publications_category",
			joinColumns = @JoinColumn(name="id_publication"),
			inverseJoinColumns = @JoinColumn(name="id_category")
	)
	@JsonManagedReference
	private Set<Category> categories;

	public Publication(int id, String title, String description, Date publicationDate, boolean enabled, int feedback,
			int bookmark, User user, PublicationType publicationType, Set<Category> categories) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.publicationDate = publicationDate;
		this.enabled = enabled;
		this.feedback = feedback;
		this.bookmark = bookmark;
		this.user = user;
		this.publicationType = publicationType;
		this.categories = categories;
	}

	public Publication(int id, String title, String description, Date publicationDate, boolean enabled, int feedback,
			int bookmark) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.publicationDate = publicationDate;
		this.enabled = enabled;
		this.feedback = feedback;
		this.bookmark = bookmark;
	}

	public Publication() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getPublicationDate() {
		return publicationDate;
	}

	public void setPublicationDate(Date publicationDate) {
		this.publicationDate = publicationDate;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public int getFeedback() {
		return feedback;
	}

	public void setFeedback(int feedback) {
		this.feedback = feedback;
	}

	public int getBookmark() {
		return bookmark;
	}

	public void setBookmark(int bookmark) {
		this.bookmark = bookmark;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public PublicationType getPublicationType() {
		return publicationType;
	}

	public void setPublicationType(PublicationType publicationType) {
		this.publicationType = publicationType;
	}

	public Set<Category> getCategories() {
		return categories;
	}

	public void setCategories(Set<Category> categories) {
		this.categories = categories;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Publication)) {
			return false;
		}
		Publication other = (Publication) obj;
		return id == other.id;
	}

	@Override
	public String toString() {
	    return "Publication{" +
	            "id=" + id +
	            ", title='" + title + '\'' +
	            ", description='" + description + '\'' +
	            ", categories=" + (categories != null ? categories.stream().map(Category::getName).collect(Collectors.joining(", ")) : "No categories") +
	            '}';
	}
	
}
