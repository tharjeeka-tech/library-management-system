package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BookCopies_InsertDto {
	
	@NotBlank(message = "Enter the Copy ID.")
	private String copy_id;
	
	@NotBlank(message = "Enter the Shelf ID.")
	private String shelf_id;
	
	@NotBlank(message = "Enter the book ID.")
	private String book_id;
	
	@NotBlank(message = "Enter the Book condition.")
	private String book_condition;
	
	@NotBlank(message = "Enter the purchase date.")
	private String purchase_date;
	
	@NotBlank(message = "Enter the price of the book.")
	private String price;
	
	@NotBlank(message = "Enter the Status.")
	private String status;

	public String getCopy_id() {
		return copy_id;
	}

	public void setCopy_id(String copy_id) {
		this.copy_id = copy_id;
	}

	public String getShelf_id() {
		return shelf_id;
	}

	public void setShelf_id(String shelf_id) {
		this.shelf_id = shelf_id;
	}

	public String getBook_id() {
		return book_id;
	}

	public void setBook_id(String book_id) {
		this.book_id = book_id;
	}

	public String getBook_condition() {
		return book_condition;
	}

	public void setBook_condition(String book_condition) {
		this.book_condition = book_condition;
	}

	public String getPurchase_date() {
		return purchase_date;
	}

	public void setPurchase_date(String purchase_date) {
		this.purchase_date = purchase_date;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
