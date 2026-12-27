package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.BookCopiesModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BookCopiesRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertBookCopy(String copy_id, String shelf_id ,String book_id , String book_condition , 
			String purchase_date,  String price ,String status) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_bookCopies_insert")
				.registerStoredProcedureParameter("copy_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("shelf_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("book_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("book_condition", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("purchase_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("price", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("copy_id", copy_id );
		query.setParameter("shelf_id", shelf_id );
		query.setParameter("book_id", book_id );
		query.setParameter("book_condition", book_condition );
		query.setParameter("purchase_date", purchase_date );
		query.setParameter("price", price );
		query.setParameter("status", status);
		
		try {
			query.execute();
			return (String) query.getOutputParameterValue("result");
			
		}catch(Exception e) {
			throw new RuntimeException("Book copy inserted Failed", e);
		}			
		
	}
	
	@SuppressWarnings("unchecked")
	public List<BookCopiesModel> copyAll() {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_bookCopies_all" , BookCopiesModel.class);
		
		return query.getResultList();
	}

}
