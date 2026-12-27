package ISR.LibraryEast.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import ISR.LibraryEast.dto.EmployeeUpdateDto;
import ISR.LibraryEast.model.EmployeeModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class EmployeeRepository {
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertEmployee( String role_id, String first_name, String last_name, String email,
			String phone, String password, String address, String join_date, 
			String status , String create_date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_employee_insert")
				.registerStoredProcedureParameter("role_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("first_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("last_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("join_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("create_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("role_id", role_id );
		query.setParameter("first_name", first_name);
		query.setParameter("last_name", last_name);
		query.setParameter("email",email );
		query.setParameter("phone",phone );
		query.setParameter("password", password );
		query.setParameter("address", address );
		query.setParameter("join_date",join_date );
		query.setParameter("status", status );
		query.setParameter("create_date", create_date);
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("failed to inserted", e);
			 
		 }		
		
	}
	
	public String updateEmployee( EmployeeUpdateDto  employeeUpdateDto ) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_employee_update")
				.registerStoredProcedureParameter("emp_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("role_id", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("first_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("last_name", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("join_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("create_date", String.class , ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class , ParameterMode.OUT);
		
		query.setParameter("emp_id", employeeUpdateDto.getEmp_id() );
		query.setParameter("role_id", employeeUpdateDto.getRole_id() );
		query.setParameter("first_name",employeeUpdateDto.getFirst_name() );
		query.setParameter("last_name",employeeUpdateDto.getLast_name() );
		query.setParameter("email", employeeUpdateDto.getEmail());
		query.setParameter("phone", employeeUpdateDto.getPhone());
		query.setParameter("password", employeeUpdateDto.getPassword() );
		query.setParameter("address", employeeUpdateDto.getAddress());
		query.setParameter("join_date",employeeUpdateDto.getJoin_date() );
		query.setParameter("status",employeeUpdateDto.getStatus() );
		query.setParameter("create_date", employeeUpdateDto.getCreate_date());
		 try {
			 query.execute();
			 return (String) query.getOutputParameterValue("result");
			 
		 }catch(Exception e) {
			 throw new RuntimeException("Failed to updated.", e);
			 
		 }				
	}

	public Map<String , String> loginEmployee(String email, String password){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_employee_login")
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("first_name", String.class, ParameterMode.OUT)
		        .registerStoredProcedureParameter("role_id", String.class, ParameterMode.OUT);
		
		query.setParameter("email", email);
		query.setParameter("password", password);		
		query.execute();
		
		Map<String, String> result = new HashMap<>();
		result.put("result", (String) query.getOutputParameterValue("result"));
		result.put("first_name", (String) query.getOutputParameterValue("first_name"));
		result.put("role_id", (String) query.getOutputParameterValue("role_id"));
		
		return result;
	}
	

	@SuppressWarnings("unchecked")
	public List<EmployeeModel> getIdEmployee(String emp_id){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_employee_getID", EmployeeModel.class)
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("emp_id", emp_id);
		
		List<EmployeeModel> list = query.getResultList();
		 String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	
	public String deleteEmployee(String emp_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_employee_delete")
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("emp_id", emp_id);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Deleted Failed" , e);
			}
	}
	
	@SuppressWarnings("unchecked")
	public List<EmployeeModel> allEmployee(){
		StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_employee_all", EmployeeModel.class);
				
		return query.getResultList();
	}
 
	
	

}
