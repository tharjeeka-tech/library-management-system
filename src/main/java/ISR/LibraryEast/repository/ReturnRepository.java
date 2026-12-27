package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.ReturnModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class ReturnRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
    public String insertReturn (String borrow_id, String received_by, String return_date, 
    		String book_condition, String remark) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_return_insert")
				.registerStoredProcedureParameter("borrow_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("received_by", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("return_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("book_condition", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("remark", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("borrow_id",  borrow_id);
		query.setParameter("received_by", received_by );
		query.setParameter("return_date", return_date  );
		query.setParameter("book_condition", book_condition );
		query.setParameter("remark", remark );
		
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }		
		
	}
    
    
    @SuppressWarnings("unchecked")
	public List<ReturnModel>  returnAll(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_return_all" , ReturnModel.class);
		return query.getResultList();
	}

}
