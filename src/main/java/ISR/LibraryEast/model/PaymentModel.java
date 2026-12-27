package ISR.LibraryEast.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="payment_table")
public class PaymentModel {
	
	@Id
	private String payment_id;
	private String fine_id;
	private String amount;
	private String payment_method;
	private String date;

	public PaymentModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getPayment_id() {
		return payment_id;
	}
	public void setPayment_id(String payment_id) {
		this.payment_id = payment_id;
	}
	public String getFine_id() {
		return fine_id;
	}
	public void setFine_id(String fine_id) {
		this.fine_id = fine_id;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getPayment_method() {
		return payment_method;
	}
	public void setPayment_method(String payment_method) {
		this.payment_method = payment_method;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	

}
