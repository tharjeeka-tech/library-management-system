package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class FineInsertDto {
	
	
	@NotBlank(message = "Enter the Borrow ID.")
	private String borrow_id;
	
	@NotBlank(message = "Enter the Additional day.")
	private String additional_day;
	
	@NotBlank(message = "Enter the amount for per day.")
	private String perday_amount;
	
	@NotBlank(message = "Enter the reason this fine.")
	private String reason;
	
	@NotBlank(message = "Enter the status of your fine.")
	private String paid_status;
	
	@NotBlank(message = "Enter the date.")
	private String date;

	public String getBorrow_id() {
		return borrow_id;
	}

	public void setBorrow_id(String borrow_id) {
		this.borrow_id = borrow_id;
	}

	public String getAdditional_day() {
		return additional_day;
	}

	public void setAdditional_day(String additional_day) {
		this.additional_day = additional_day;
	}

	public String getPerday_amount() {
		return perday_amount;
	}

	public void setPerday_amount(String perday_amount) {
		this.perday_amount = perday_amount;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getPaid_status() {
		return paid_status;
	}

	public void setPaid_status(String paid_status) {
		this.paid_status = paid_status;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}


	
}
