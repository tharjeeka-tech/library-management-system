package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.BookShelfModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BookShelfRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertBookShelf(String shelf_id , String shelf_row,String title ,
			String language) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_bookShelf_insert")
				.registerStoredProcedureParameter("shelf_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("shelf_row", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("title", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("language", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("shelf_id", shelf_id );
		query.setParameter("shelf_row", shelf_row );
		query.setParameter("title", title );
		query.setParameter("language", language);
		
		try {
			query.execute();
			return (String)query.getOutputParameterValue("result");
			
		}catch(Exception e) {
			
			throw new RuntimeException("Insert failed.",e);
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<BookShelfModel> bookShelfAll(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_bookShelf_all", BookShelfModel.class);		
		return query.getResultList();		
	}

}
