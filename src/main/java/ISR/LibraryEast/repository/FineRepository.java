package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.dto.FineUpdateDto;
import ISR.LibraryEast.model.FineModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class FineRepository {
	

	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertFine(String borrow_id, String additional_day, String perday_amount, String reason,
			String paid_status, String date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_fine_insert")
				.registerStoredProcedureParameter("borrow_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("additional_day", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("perday_amount", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("reason", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("paid_status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("borrow_id", borrow_id);
		query.setParameter("additional_day", additional_day );
		query.setParameter("perday_amount", perday_amount );
		query.setParameter("reason", reason);
		query.setParameter("paid_status", paid_status );
		query.setParameter("date", date );
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }		
		
	}
	
	public String updateFine(FineUpdateDto fineUpdateDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_fine_update")
				.registerStoredProcedureParameter("fine_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("borrow_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("additional_day", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("perday_amount", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("fine_amount", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("reason", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("paid_status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("fine_id", fineUpdateDto.getFine_id() );
		query.setParameter("borrow_id",fineUpdateDto.getBorrow_id());
		query.setParameter("additional_day", fineUpdateDto.getAdditional_day() );
		query.setParameter("perday_amount", fineUpdateDto.getPerday_amount());
		query.setParameter("fine_amount", fineUpdateDto.getFine_amount());
		query.setParameter("reason", fineUpdateDto.getReason() );
		query.setParameter("paid_status", fineUpdateDto.getPaid_status() );
		query.setParameter("date", fineUpdateDto.getDate());
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("failed to updated", e);			 
		 }				
	}
	
	@SuppressWarnings("unchecked")
	public List<FineModel> getIdFine(String fine_id){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_fine_getID", FineModel.class)
				.registerStoredProcedureParameter("fine_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("fine_id", fine_id);
		
		List<FineModel> list = query.getResultList();
		 String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	

	public String deleteFine(String fine_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_fine_delete")
				.registerStoredProcedureParameter("fine_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("fine_id", fine_id);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Deleted Failed" , e);
			}
	}
	
	 @SuppressWarnings("unchecked")
		public List<FineModel> allfine(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_fine_all", FineModel.class);
					
			return query.getResultList();
		}
	 

	
}
