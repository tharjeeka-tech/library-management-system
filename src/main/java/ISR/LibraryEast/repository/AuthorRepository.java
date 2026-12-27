package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.AuthorModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class AuthorRepository {
	
	@PersistenceContext
	private EntityManager EntityManager;
	
	public String insertAuthor(String author_id , String author_name, String country ,String biography ) {
	
	StoredProcedureQuery query = EntityManager.createStoredProcedureQuery("sp_author_insert")
			.registerStoredProcedureParameter("author_id", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("author_name", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("country", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("biography", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
			
	query.setParameter("author_id", author_id);
	query.setParameter("author_name", author_name);
	query.setParameter("country", country);
	query.setParameter("biography", biography);
	
	try{
        query.execute();
        return (String) query.getOutputParameterValue("result");
		}
		catch(Exception e) {
			throw new RuntimeException("Author Inserted Failed" , e);
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<AuthorModel> authorAll() {
		StoredProcedureQuery query = EntityManager.createStoredProcedureQuery("sp_author_all" , AuthorModel.class);
		
		return query.getResultList();
	}

}
