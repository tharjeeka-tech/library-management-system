package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.dto.PaymentUpdateDto;
import ISR.LibraryEast.model.PaymentModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class PaymentRepository {
	

	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertPayment( String fine_id, String  amount, String payment_method, String date ) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_insert")
				.registerStoredProcedureParameter("fine_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("amount", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("payment_method", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("fine_id",fine_id );
		query.setParameter("amount", amount );
		query.setParameter("payment_method", payment_method  );
		query.setParameter("date", date );
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);			 
		 }		
		
	}
	
	
	
	public String updatePayment(PaymentUpdateDto paymentUpdateDto ) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_update")
				.registerStoredProcedureParameter("payment_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("fine_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("amount", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("payment_method", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("payment_id", paymentUpdateDto.getPayment_id());
		query.setParameter("fine_id", paymentUpdateDto.getFine_id() );
		query.setParameter("amount", paymentUpdateDto.getAmount());
		query.setParameter("payment_method", paymentUpdateDto.getPayment_method() );
		query.setParameter("date", paymentUpdateDto.getDate() );
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to updated", e);			 
		 }		
		
	}
	

	@SuppressWarnings("unchecked")
	public List<PaymentModel> getIdPayment(String payment_id){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_getID", PaymentModel.class)
				.registerStoredProcedureParameter("payment_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("payment_id", payment_id);
		
		List<PaymentModel> list = query.getResultList();
		 String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}

	

	public String deletePayment(String payment_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_delete")
				.registerStoredProcedureParameter("payment_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("payment_id", payment_id);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Deleted Failed" , e);
			}
	}
	
	@SuppressWarnings("unchecked")
	public List<PaymentModel> allPayment(){
		StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_payment_all", PaymentModel.class);
				
		return query.getResultList();
	}
}
