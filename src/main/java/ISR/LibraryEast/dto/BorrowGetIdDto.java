package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BorrowGetIdDto {
	
	@NotBlank(message = "Ener the Borrow ID.")
	private String borrow_id;

	public String getBorrow_id() {
		return borrow_id;
	}

	public void setBorrow_id(String borrow_id) {
		this.borrow_id = borrow_id;
	}

	

}
