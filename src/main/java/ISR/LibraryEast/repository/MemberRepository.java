package ISR.LibraryEast.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.dto.MemberUpdateDto;
import ISR.LibraryEast.model.MemberModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class MemberRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertMember( String mem_type, String first_name , String last_name, String email,
			String phone , String password, String dob , String gender , 
			String address , String registration_date , String expiry_date , String status , String create_at) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_member_insert")
				.registerStoredProcedureParameter("mem_type", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("first_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("last_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("dob", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("gender", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("registration_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("expiry_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("create_at", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("mem_type", mem_type);
		query.setParameter("first_name", first_name);
		query.setParameter("last_name", last_name );
		query.setParameter("email", email );
		query.setParameter("phone", phone);
		query.setParameter("password", password);
		query.setParameter("dob",dob);
		query.setParameter("gender", gender);
		query.setParameter("address",address );
		query.setParameter("registration_date", registration_date );
		query.setParameter("expiry_date",expiry_date );
		query.setParameter("status", status  );
		query.setParameter("create_at", create_at);
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to inserted", e);
			 
		 }		
		
	}
	
	
	public String UpdateMember(MemberUpdateDto memberUpdateDto ) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_member_update")
				.registerStoredProcedureParameter("member_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("mem_type", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("first_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("last_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("dob", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("gender", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("registration_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("expiry_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("create_at", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("member_id", memberUpdateDto.getMember_id());
		query.setParameter("mem_type",memberUpdateDto.getMem_type() );
		query.setParameter("first_name",memberUpdateDto.getFirst_name() );
		query.setParameter("last_name", memberUpdateDto.getLast_name() );
		query.setParameter("email", memberUpdateDto.getEmail() );
		query.setParameter("phone", memberUpdateDto.getPhone());
		query.setParameter("password", memberUpdateDto.getPassword() );
		query.setParameter("dob", memberUpdateDto.getDob());
		query.setParameter("gender", memberUpdateDto.getGender());
		query.setParameter("address",memberUpdateDto.getAddress() );
		query.setParameter("registration_date", memberUpdateDto.getRegistration_date() );
		query.setParameter("expiry_date", memberUpdateDto.getExpiry_date());
		query.setParameter("status", memberUpdateDto.getStatus());
		query.setParameter("create_at", memberUpdateDto.getCreate_at());
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to updated.", e);
			 
		 }		
		
	}
	
	
	public Map<String , String> loginMember(String email, String password){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_member_login")
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("first_name", String.class, ParameterMode.OUT);
		
		query.setParameter("email", email);
		query.setParameter("password", password);		
		query.execute();
		
		Map<String, String> result = new HashMap<>();
		result.put("result", (String) query.getOutputParameterValue("result"));
		result.put("first_name", (String) query.getOutputParameterValue("first_name"));
	
		return result;
	}
	

	

	@SuppressWarnings("unchecked")
	public List<MemberModel> getIdMember(String member_id){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_member_getId", MemberModel.class)
				.registerStoredProcedureParameter("member_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("member_id", member_id);
		
		List<MemberModel> list = query.getResultList();
		 String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	
	public String deleteMember(String member_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_member_delete")
				.registerStoredProcedureParameter("member_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("member_id", member_id);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Deleted Failed" , e);
			}
	}
	
	@SuppressWarnings("unchecked")
	public List<MemberModel> allMember(){
		StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_member_all", MemberModel.class);
				
		return query.getResultList();
	}
 
	
	
}
