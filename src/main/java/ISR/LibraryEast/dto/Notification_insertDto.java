package ISR.LibraryEast.dto;

import jakarta.validation.constraints.NotBlank;

public class Notification_insertDto {
	
	@NotBlank(message = "Ener the Member ID.")
	private String member_id;
	
	@NotBlank(message = "Ener the Title.")
	private String title;
	
	@NotBlank(message = "Ener the Message.")
	private String message;
	
	@NotBlank(message = "Ener the Notification type.")
	private String notification_type;
	
	@NotBlank(message = "Ener the Date.")
	private String date;

	public String getMember_id() {
		return member_id;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getNotification_type() {
		return notification_type;
	}

	public void setNotification_type(String notification_type) {
		this.notification_type = notification_type;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	
}
