package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BookGetIdDto {
	
	@NotBlank(message = "Ener the Book ID.")
	private String book_id;

	public String getBook_id() {
		return book_id;
	}

	public void setBook_id(String book_id) {
		this.book_id = book_id;
	}
	
	

}
