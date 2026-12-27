package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthorInsertDto {
	
	
	@NotBlank(message = "Ener the Author ID.")
	private String author_id;
	
	@NotBlank(message = "Ener the Author Name.")
	private String author_name;
	
	@NotBlank(message = "Ener the Country.")
	private String country;
	
	@NotBlank(message = "Ener the Biography.")
	private String biography;

	public String getAuthor_id() {
		return author_id;
	}

	public void setAuthor_id(String author_id) {
		this.author_id = author_id;
	}

	public String getAuthor_name() {
		return author_name;
	}

	public void setAuthor_name(String author_name) {
		this.author_name = author_name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getBiography() {
		return biography;
	}

	public void setBiography(String biography) {
		this.biography = biography;
	}

	
}
