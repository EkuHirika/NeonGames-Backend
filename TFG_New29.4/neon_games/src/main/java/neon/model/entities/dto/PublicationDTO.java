package neon.model.entities.dto;

import java.util.Set;


public class PublicationDTO {
	
    private String title;
    private String description;
    private Set<String> categories;
    //Add image

	public PublicationDTO() {
	}

	public PublicationDTO(String title, String description, Set<String> categories) {
		super();
		this.title = title;
		this.description = description;
		this.categories = categories;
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
	
	public Set<String> getCategories() {
		return categories;
	}

	public void setCategories(Set<String> categories) {
		this.categories = categories;
	}

	@Override
	public String toString() {
		return "PublicationDTO [title=" + title + ", description=" + description + ", categories="
				+ categories + "]";
	}

}
