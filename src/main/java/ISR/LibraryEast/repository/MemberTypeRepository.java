package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.MemberTypeModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class MemberTypeRepository {

	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertMemberType( String memberType_id, String mem_type , String maximum_book, String loan_periods,
			String  fine_perDay ) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_memberType_insert")
				.registerStoredProcedureParameter("memberType_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("mem_type", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("maximum_book", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("loan_periods", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("fine_perDay", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("memberType_id", memberType_id);
		query.setParameter("mem_type", mem_type);
		query.setParameter("maximum_book", maximum_book  );
		query.setParameter("loan_periods",loan_periods );
		query.setParameter("fine_perDay", fine_perDay);
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }				
	}
	
	@SuppressWarnings("unchecked")
	public List<MemberTypeModel>  allMemType(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_memberType_all", MemberTypeModel.class);
		
		return query.getResultList();
		
	}
}
