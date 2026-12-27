package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BookCategorty_InsertDto {
	
	@NotBlank(message = "Enter the Category ID.")
	private String category_id;
	
	@NotBlank(message = "Enter the Category Name.")
	private String category_name;
	
	@NotBlank(message = "Enter the Description.")
	private String description;
	
	@NotBlank(message = "Enter the Status.")
	private String status;

	public String getCategory_id() {
		return category_id;
	}

	public void setCategory_id(String category_id) {
		this.category_id = category_id;
	}

	public String getCategory_name() {
		return category_name;
	}

	public void setCategory_name(String category_name) {
		this.category_name = category_name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
