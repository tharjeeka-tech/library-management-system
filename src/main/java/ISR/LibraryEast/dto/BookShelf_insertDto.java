package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BookShelf_insertDto {
	
	@NotBlank(message = "Enter the Shelf ID.")
	private String shelf_id;
	
	@NotBlank(message = "Enter the Shelf row no.")
	private String shelf_row;
	
	@NotBlank(message = "Enter the title of the Shelf.")
	private String title;
	
	@NotBlank(message = "Enter the Language.")
	private String language;

	public String getShelf_id() {
		return shelf_id;
	}

	public void setShelf_id(String shelf_id) {
		this.shelf_id = shelf_id;
	}

	public String getShelf_row() {
		return shelf_row;
	}

	public void setShelf_row(String shelf_row) {
		this.shelf_row = shelf_row;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}
	
	

}
