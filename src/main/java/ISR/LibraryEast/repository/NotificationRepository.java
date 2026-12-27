package ISR.LibraryEast.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.model.NotificationModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class NotificationRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	
	public String insertNotifi(String member_id, String title, String message, String notification_type,
			String date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_notification_insert")
				.registerStoredProcedureParameter("member_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("title", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("message", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("notification_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		
		query.setParameter("member_id", member_id);
		query.setParameter("title", title);
		query.setParameter("message", message);
		query.setParameter("notification_type", notification_type);
		query.setParameter("date", date);
		
		
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }	
	}

	@SuppressWarnings("unchecked")
	public List<NotificationModel>  nortificationAll(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_notification_all" , NotificationModel.class);
		return query.getResultList();
	}

	
}
