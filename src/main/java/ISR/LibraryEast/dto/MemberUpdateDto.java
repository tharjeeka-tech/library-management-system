package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class MemberUpdateDto {
	
	@NotBlank(message = "Enter the Member ID.")
	private String member_id;
	
	@NotBlank(message = "Enter the type of Member.")
	private String mem_type;
	
	@NotBlank(message = "Enter the first name.")
	private String first_name;
	
	@NotBlank(message = "Enter the last name.")
	private String last_name;
	
	@NotBlank(message = "Enter the email.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String email;
	
	@NotBlank(message = "Enter the phone.")
	@Pattern( regexp = "^00[1-9]\\d{7,14}$",
		   message = "Enter a valid mobile number with country code (e.g., 00919876543210).")
	private String phone;
	
	@NotBlank(message = "Enter the password.")
	@Pattern( regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
    message = "Password must contain at least:\n-1 digit\n-1 lowercase\n-1 "
    		+ "uppercase\n-1 special character\n-Minimum 4 characters")
	private String password;
	
	@NotBlank(message = "Enter the DOB.")
	private String dob;
	
	@NotBlank(message = "Enter the gender.")
	private String gender;
	
	@NotBlank(message = "Enter the Address.")
	private String address;
	
	@NotBlank(message = "Enter the Your registration date.")
	private String registration_date;
	
	@NotBlank(message = "Enter the Expiry date.")
	private String expiry_date;
	
	@NotBlank(message = "Enter the status.")
	private String status;
	
	@NotBlank(message = "Enter the time of your registration creation.")
	private String create_at;

	public String getMember_id() {
		return member_id;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public String getMem_type() {
		return mem_type;
	}

	public void setMem_type(String mem_type) {
		this.mem_type = mem_type;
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

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRegistration_date() {
		return registration_date;
	}

	public void setRegistration_date(String registration_date) {
		this.registration_date = registration_date;
	}

	public String getExpiry_date() {
		return expiry_date;
	}

	public void setExpiry_date(String expiry_date) {
		this.expiry_date = expiry_date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreate_at() {
		return create_at;
	}

	public void setCreate_at(String create_at) {
		this.create_at = create_at;
	}
	
	

}
