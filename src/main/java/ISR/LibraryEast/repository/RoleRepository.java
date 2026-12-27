package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.RoleModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class RoleRepository {
	

	@PersistenceContext
	private EntityManager entityManager;
	
    public String insertReturn (String role_id, String role_name ) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_role_insert")
				.registerStoredProcedureParameter("role_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("role_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("role_id",role_id );
		query.setParameter("role_name",role_name );
	
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }		
		
	}
    
    @SuppressWarnings("unchecked")
	public List<RoleModel> allRole(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_role_all", RoleModel.class);
				
		return query.getResultList();
	}
 

}
