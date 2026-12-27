package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class Member_getIdDto {
	
	@NotBlank(message = "Enter the Member ID.")
	private String member_id;

	public String getMember_id() {
		return member_id;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}
	
	

}
