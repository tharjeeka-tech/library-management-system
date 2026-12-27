package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class FineGetIdDto {
	
	@NotBlank(message = "Enter the Fine ID.")
	private String fine_id;

	public String getFine_id() {
		return fine_id;
	}

	public void setFine_id(String fine_id) {
		this.fine_id = fine_id;
	}
	
	

}
