package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmployeeUpdateDto {
	
	@NotBlank(message = "Enter the Employee ID.")
	private String emp_id;
	
	@NotBlank(message = "Enter the role ID.")
	private String role_id;
	
	@NotBlank(message = "Enter the First Name.")
	private String first_name;
	
	@NotBlank(message = "Enter the last Name.")
	private String last_name;
	
	@NotBlank(message = "Enter the Email.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String email;
	
	@NotBlank(message = "Enter the Phone.")
	@Pattern( regexp = "^00[1-9]\\d{7,14}$",
	   message = "Enter a valid mobile number with country code (e.g., 00919876543210).")
	private String phone;
	
	@NotBlank(message = "Enter the Password.")
	@Pattern( regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
    message = "Password must contain at least:\n-1 digit\n-1 lowercase\n-1 "
    		+ "uppercase\n-1 special character\n-Minimum 4 characters")
	private String password;
	
	@NotBlank(message = "Enter the Address.")
	private String address;
	
	@NotBlank(message = "Enter the Join date.")
	private String join_date;
	
	@NotBlank(message = "Enter the Status.")
	private String status;
	
	@NotBlank(message = "Enter the Create Date.")
	private String create_date;

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}

	public String getFirst_name() {
		return first_name;
	}

	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}

	public String getLast_name() {
		return last_name;
	}

	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getJoin_date() {
		return join_date;
	}

	public void setJoin_date(String join_date) {
		this.join_date = join_date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreate_date() {
		return create_date;
	}

	public void setCreate_date(String create_date) {
		this.create_date = create_date;
	}

	
}
