package ISR.LibraryEast.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "memberType_table")
public class MemberTypeModel {
	
	@Id
	private String memberType_id;
	private String mem_type;
	private String maximum_book;
	private String loan_periods;
	private String fine_perDay;
	public MemberTypeModel() {
		super();
		// TODO Auto-generated constructor stub
	}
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
