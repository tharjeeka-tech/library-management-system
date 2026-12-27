package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class Payment_getIdDto {
	
	@NotBlank(message = "Enter the payment Id.")
	private String payment_id;

	public String getPayment_id() {
		return payment_id;
	}

	public void setPayment_id(String payment_id) {
		this.payment_id = payment_id;
	}
	
	

}
