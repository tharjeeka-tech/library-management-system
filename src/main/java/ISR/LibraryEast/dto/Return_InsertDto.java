package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class Return_InsertDto {
	
	
	@NotBlank(message = "Enter the Borrowed Id.")
	private String borrow_id;
	
	@NotBlank(message = "Enter the receiver name/id.")
	private String received_by;
	
	@NotBlank(message = "Enter the return date")
	private String return_date;
	
	@NotBlank(message = "Enter the Book condition after borrow the book.")
	private String book_condition;
	
	@NotBlank(message = "Enter the remark of this borrow.")
	private String remark;

	public String getBorrow_id() {
		return borrow_id;
	}

	public void setBorrow_id(String borrow_id) {
		this.borrow_id = borrow_id;
	}

	public String getReceived_by() {
		return received_by;
	}

	public void setReceived_by(String received_by) {
		this.received_by = received_by;
	}

	public String getReturn_date() {
		return return_date;
	}

	public void setReturn_date(String return_date) {
		this.return_date = return_date;
	}

	public String getBook_condition() {
		return book_condition;
	}

	public void setBook_condition(String book_condition) {
		this.book_condition = book_condition;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	
	
}
