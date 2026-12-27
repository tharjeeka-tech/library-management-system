package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BookUpdateDto {
	
	@NotBlank(message = "Ener the Book ID.")
	private String book_id;
	
	@NotBlank(message = "Ener the Category.")
	private String category;
	
	@NotBlank(message = "Ener the Title of the book.")
	private String title;
	
	@NotBlank(message = "Ener the Author.")
	private String author;
	
	@NotBlank(message = "Ener the Publisher.")
	private String publisher;
	
	@NotBlank(message = "Ener the Edition.")
	private String edition;
	
	@NotBlank(message = "Ener the Language of the book.")
	private String language;
	
	@NotBlank(message = "Ener the published year of the book.")
	private String publication_year;
	
	@NotBlank(message = "Ener the description.")
	private String description;
	
	@NotBlank(message = "Ener the Cover Image.")
	private String cover_image;
	
	@NotBlank(message = "Ener the date.")
	private String add_at;

	public String getBook_id() {
		return book_id;
	}

	public void setBook_id(String book_id) {
		this.book_id = book_id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getEdition() {
		return edition;
	}

	public void setEdition(String edition) {
		this.edition = edition;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getPublication_year() {
		return publication_year;
	}

	public void setPublication_year(String publication_year) {
		this.publication_year = publication_year;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCover_image() {
		return cover_image;
	}

	public void setCover_image(String cover_image) {
		this.cover_image = cover_image;
	}

	public String getAdd_at() {
		return add_at;
	}

	public void setAdd_at(String add_at) {
		this.add_at = add_at;
	}
	
	

}
