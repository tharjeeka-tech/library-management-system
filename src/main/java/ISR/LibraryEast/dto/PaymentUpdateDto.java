package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class PaymentUpdateDto {
	
	@NotBlank(message = "Enter the payment Id.")
	private String payment_id;
	
	@NotBlank(message = "Enter the payment Id.")
	private String fine_id;
	
	@NotBlank(message = "Enter the amount.")
	private String amount;
	
	@NotBlank(message = "Enter the payment method.")
	private String payment_method;
	
	@NotBlank(message = "Enter the date.")
	private String date;


	public String getPayment_id() {
		return payment_id;
	}

	public void setPayment_id(String payment_id) {
		this.payment_id = payment_id;
	}

	public String getFine_id() {
		return fine_id;
	}

	public void setFine_id(String fine_id) {
		this.fine_id = fine_id;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getPayment_method() {
		return payment_method;
	}

	public void setPayment_method(String payment_method) {
		this.payment_method = payment_method;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}



}
