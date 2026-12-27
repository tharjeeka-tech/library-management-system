package ISR.LibraryEast.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookCopies_table")
public class BookCopiesModel {
	
	@Id
	private String copy_id;
	private String shelf_id;
	private String book_id;
	private String book_condition;
	private String purchase_date;
	private String price;
	private String status;
	public BookCopiesModel() {
		super();
		// TODO Auto-generated constructor stub
	}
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
