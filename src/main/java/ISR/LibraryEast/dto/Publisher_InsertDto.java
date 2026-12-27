package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Publisher_InsertDto {
	
	@NotBlank(message = "Enter the Publisher Name.")
	private String publisher_name;
	
	@NotBlank(message = "Enter the Publisher address.")
	private String address;
	
	@NotBlank(message = "Enter the Publisher Phone.")
	@Pattern( regexp = "^00[1-9]\\d{7,14}$",
	   message = "Enter a valid mobile number with country code (e.g., 00919876543210).")
	private String phone;
	
	@NotBlank(message = "Enter the Publisher email.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String email;

	public String getPublisher_name() {
		return publisher_name;
	}

	public void setPublisher_name(String publisher_name) {
		this.publisher_name = publisher_name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
	
}
