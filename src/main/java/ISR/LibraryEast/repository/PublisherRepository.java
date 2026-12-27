package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.PublisherModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class PublisherRepository {
	

	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertPublisher(String publisher_name, String address, String phone, String email) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_publisher_insert")
				.registerStoredProcedureParameter("publisher_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("publisher_name", publisher_name );
		query.setParameter("address", address );
		query.setParameter("phone", phone );
		query.setParameter("email", email );
		
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }				
	}
	
	@SuppressWarnings("unchecked")
	public List<PublisherModel>  publisherAll(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_publisher_all" , PublisherModel.class);
		return query.getResultList();
	}

}
