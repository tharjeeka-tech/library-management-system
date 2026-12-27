package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import ISR.LibraryEast.dto.BookUpdateDto;
import ISR.LibraryEast.model.BookModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BookRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertBook(String category , String title , String author ,String publisher,
			String edition , String language , String publication_year , String description , 
			String cover_image,String add_at) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_book_insert")
				.registerStoredProcedureParameter("category", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("title", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("author", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("publisher", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("edition", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("language", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("publication_year", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("cover_image", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("add_at", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("category", category);
		query.setParameter("title", title);
		query.setParameter("author", author);
		query.setParameter("publisher",publisher );
		query.setParameter("edition", edition);
		query.setParameter("language", language );
		query.setParameter("publication_year", publication_year );
		query.setParameter("description", description );
		query.setParameter("cover_image", cover_image );
		query.setParameter("add_at", add_at );
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }		
		
	}
	
	public String updateBook(BookUpdateDto bookUpdateDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_book_update")
				.registerStoredProcedureParameter("book_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("category", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("title", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("author", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("publisher", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("edition", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("language", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("publication_year", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cover_image", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("add_at", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("book_id", bookUpdateDto.getBook_id());
		query.setParameter("category", bookUpdateDto.getCategory());
		query.setParameter("title", bookUpdateDto.getTitle());
		query.setParameter("author", bookUpdateDto.getAuthor());
		query.setParameter("publisher", bookUpdateDto.getPublisher());
		query.setParameter("edition", bookUpdateDto.getEdition());
		query.setParameter("language", bookUpdateDto.getLanguage());
		query.setParameter("publication_year", bookUpdateDto.getPublication_year());
		query.setParameter("description", bookUpdateDto.getDescription());
		query.setParameter("cover_image", bookUpdateDto.getCover_image());
		query.setParameter("add_at", bookUpdateDto.getAdd_at());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Update Failed" , e);
			}

	}
	
	@SuppressWarnings("unchecked")
	public List<BookModel> getIdBook(String book_id){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_book_getId", BookModel.class)
				.registerStoredProcedureParameter("book_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("book_id", book_id);
		
		List<BookModel> list = query.getResultList();
		 String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	
	public String deleteBook(String book_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_book_delete")
				.registerStoredProcedureParameter("book_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("book_id", book_id);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Deleted Failed" , e);
			}
	}
	
	 @SuppressWarnings("unchecked")
		public List<BookModel> allBook(){
			StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_book_all", BookModel.class);
					
			return query.getResultList();
		}
	 

}
