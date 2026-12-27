package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.dto.BorrowUpdateDto;
import ISR.LibraryEast.model.BorrowModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BorrowRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertBorrow(String member_id , String copy_id, String issued_by,
			String issued_date , String status) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_borrow_insert")
				.registerStoredProcedureParameter("member_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("copy_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("issued_by", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("issued_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("member_id", member_id);
		query.setParameter("copy_id",copy_id);
		query.setParameter("issued_by", issued_by);
		query.setParameter("issued_date", issued_date);
		query.setParameter("status", status );
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }	
	}
	
	public String updateBorrow(BorrowUpdateDto borrowUpdateDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_borrow_update")
				.registerStoredProcedureParameter("borrow_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("member_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("copy_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("issued_by", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("issued_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("borrow_id", borrowUpdateDto.getBorrow_id());
		query.setParameter("member_id", borrowUpdateDto.getMember_id());
		query.setParameter("copy_id",borrowUpdateDto.getCopy_id());
		query.setParameter("issued_by", borrowUpdateDto.getIssued_by());
		query.setParameter("issued_date", borrowUpdateDto.getIssued_date());
		query.setParameter("status", borrowUpdateDto.getStatus());
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to updated.", e);
			 
		 }	
	}
	
	@SuppressWarnings("unchecked")
	public List<BorrowModel> getIdBorrow(String borrow_id){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_borrow_getID", BorrowModel.class)
				.registerStoredProcedureParameter("borrow_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("borrow_id", borrow_id);
		
		List<BorrowModel> list = query.getResultList();
		 String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	

	public String deleteBorrow(String borrow_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_borrow_delete")
				.registerStoredProcedureParameter("borrow_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("borrow_id", borrow_id);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Deleted Failed" , e);
			}
	}
	
	 @SuppressWarnings("unchecked")
		public List<BorrowModel> allBorrow(){
			StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_borrow_all", BorrowModel.class);
					
			return query.getResultList();
		}
}
