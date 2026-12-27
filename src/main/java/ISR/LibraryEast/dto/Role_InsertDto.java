package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class Role_InsertDto {
	
	@NotBlank(message = "Enter the Role id.")
	private String role_id;
	
	@NotBlank(message = "Enter the Role Name.")
	private String role_name;

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}

	public String getRole_name() {
		return role_name;
	}

	public void setRole_name(String role_name) {
		this.role_name = role_name;
	}
	
	

}
