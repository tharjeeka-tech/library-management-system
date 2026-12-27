package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class Employee_GetIdDto {
	
	@NotBlank(message = "Enter the Employee ID.")
	private String emp_id;

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	
	

}
