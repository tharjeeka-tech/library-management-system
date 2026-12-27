package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.BookCategoryModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BookCategoryRepository {
	
	@PersistenceContext
	private EntityManager EntityManager;
	
	public String insertBookCategory(String category_id , String category_name , String description , String status) {
		
		StoredProcedureQuery query = EntityManager.createStoredProcedureQuery("sp_bookCategory_insert")
				.registerStoredProcedureParameter("category_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("category_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("category_id", category_id);
		query.setParameter("category_name", category_name);
		query.setParameter("description", description);
		query.setParameter("status", status);
		
		try {
			query.execute();
			return (String)query.getOutputParameterValue("result");		
		}
		catch(Exception e) {
			throw new RuntimeException("Book category failed to add.", e);
		}		
		
	}
	
	@SuppressWarnings("unchecked")
	public List<BookCategoryModel>  bookCategoryAll(){
		StoredProcedureQuery query = EntityManager.createStoredProcedureQuery("sp_bookCategory_all" , BookCategoryModel.class);
		
		return query.getResultList();
	}

}
