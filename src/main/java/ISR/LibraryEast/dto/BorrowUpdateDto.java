package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class BorrowUpdateDto {
	
	@NotBlank(message = "Ener the Borrow ID.")
	private String borrow_id;
	
	@NotBlank(message = "Ener the member ID.")
	private String member_id;
	
	@NotBlank(message = "Ener the copy ID.")
	private String copy_id;
	
	@NotBlank(message = "Ener the issued person.")
	private String issued_by;
	
	@NotBlank(message = "Ener the issued date.")
	private String issued_date;
	
	@NotBlank(message = "Ener the status of barrow.")
	private String status;

	public String getBorrow_id() {
		return borrow_id;
	}

	public void setBorrow_id(String borrow_id) {
		this.borrow_id = borrow_id;
	}

	public String getMember_id() {
		return member_id;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public String getCopy_id() {
		return copy_id;
	}

	public void setCopy_id(String copy_id) {
		this.copy_id = copy_id;
	}

	public String getIssued_by() {
		return issued_by;
	}

	public void setIssued_by(String issued_by) {
		this.issued_by = issued_by;
	}

	public String getIssued_date() {
		return issued_date;
	}

	public void setIssued_date(String issued_date) {
		this.issued_date = issued_date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
}
