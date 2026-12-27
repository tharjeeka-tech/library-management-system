package ISR.LibraryEast.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fine_table")
public class FineModel {
	
	@Id
	private String fine_id;
	private String borrow_id;
	private String additional_day;
	private String perday_amount;
	private String fine_amount;
	private String reason;
	private String paid_status;
	private String date;
	public FineModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getFine_id() {
		return fine_id;
	}
	public void setFine_id(String fine_id) {
		this.fine_id = fine_id;
	}
	public String getBorrow_id() {
		return borrow_id;
	}
	public void setBorrow_id(String borrow_id) {
		this.borrow_id = borrow_id;
	}
	public String getAdditional_day() {
		return additional_day;
	}
	public void setAdditional_day(String additional_day) {
		this.additional_day = additional_day;
	}
	public String getPerday_amount() {
		return perday_amount;
	}
	public void setPerday_amount(String perday_amount) {
		this.perday_amount = perday_amount;
	}
	public String getFine_amount() {
		return fine_amount;
	}
	public void setFine_amount(String fine_amount) {
		this.fine_amount = fine_amount;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getPaid_status() {
		return paid_status;
	}
	public void setPaid_status(String paid_status) {
		this.paid_status = paid_status;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	
}
