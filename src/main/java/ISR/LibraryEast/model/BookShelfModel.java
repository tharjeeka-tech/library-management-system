package ISR.LibraryEast.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookShelf_table")
public class BookShelfModel {
	
	@Id
	private String shelf_id;
	private String shelf_row;
	private String title;
	private String language;
	public BookShelfModel() {
		super();
		// TODO Auto-generated constructor stub
	}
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
