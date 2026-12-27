package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class MemberType_insertDto {
	
	@NotBlank(message = "Enter the Type-ID of the member.")
	private String memberType_id;
	
	@NotBlank(message = "Enter the Type of the member.")
	private String mem_type;
	
	@NotBlank(message = "Enter the maximum number of books a member can borrow at a time.")
	private String maximum_book;
	
	@NotBlank(message = "Enter the minimum period for each turn of barrow.")
	private String loan_periods;
	
	@NotBlank(message = "Enter the fine for extra day.")
	private String fine_perDay;

	public String getMemberType_id() {
		return memberType_id;
	}

	public void setMemberType_id(String memberType_id) {
		this.memberType_id = memberType_id;
	}

	public String getMem_type() {
		return mem_type;
	}

	public void setMem_type(String mem_type) {
		this.mem_type = mem_type;
	}

	public String getMaximum_book() {
		return maximum_book;
	}

	public void setMaximum_book(String maximum_book) {
		this.maximum_book = maximum_book;
	}

	public String getLoan_periods() {
		return loan_periods;
	}

	public void setLoan_periods(String loan_periods) {
		this.loan_periods = loan_periods;
	}

	public String getFine_perDay() {
		return fine_perDay;
	}

	public void setFine_perDay(String fine_perDay) {
		this.fine_perDay = fine_perDay;
	}
	
	

}
