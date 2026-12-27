package ISR.LibraryEast.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ISR.LibraryEast.dto.EmployeeInsertDto;
import ISR.LibraryEast.dto.EmployeeUpdateDto;
import ISR.LibraryEast.dto.Employee_GetIdDto;
import ISR.LibraryEast.dto.Employee_loginDto;
import ISR.LibraryEast.dto.Notification_insertDto;
import ISR.LibraryEast.dto.Role_InsertDto;
import ISR.LibraryEast.model.BookCategoryModel;
import ISR.LibraryEast.model.BookCopiesModel;
import ISR.LibraryEast.model.BookModel;
import ISR.LibraryEast.model.BookShelfModel;
import ISR.LibraryEast.model.EmployeeModel;
import ISR.LibraryEast.model.FineModel;
import ISR.LibraryEast.model.PublisherModel;
import ISR.LibraryEast.model.ReturnModel;
import ISR.LibraryEast.model.RoleModel;
import ISR.LibraryEast.repository.BookCategoryRepository;
import ISR.LibraryEast.repository.BookCopiesRepository;
import ISR.LibraryEast.repository.BookRepository;
import ISR.LibraryEast.repository.BookShelfRepository;
import ISR.LibraryEast.repository.EmployeeRepository;
import ISR.LibraryEast.repository.FineRepository;
import ISR.LibraryEast.repository.NotificationRepository;
import ISR.LibraryEast.repository.PublisherRepository;
import ISR.LibraryEast.repository.ReturnRepository;
import ISR.LibraryEast.repository.RoleRepository;
import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private BookCategoryRepository bookCategoryRepository;
	
	@Autowired
	private BookCopiesRepository bookCopiesRepository;
	
	@Autowired
	private BookShelfRepository bookShelfRepository;
	
	@Autowired
	private PublisherRepository publisherRepository;
	
	@Autowired
	private ReturnRepository returnRepository;
	
	@Autowired
	private  FineRepository fineRepository;
	
	@Autowired
	private NotificationRepository notificationRepository;
	
	
	@GetMapping("/roleEmp")
	public String roleEmp(Model model) {
		model.addAttribute("insertDto", new Role_InsertDto());
		return "Role";
	}
	
	@PostMapping("/roleInsert")
	public String roleInsert(Model model,
			@Valid @ModelAttribute("insertDto") Role_InsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {		
			return "Role";
		}
		
		String res = roleRepository.insertReturn(insertDto.getRole_id(), insertDto.getRole_name());
		
		if(res != null &&
				 res.equalsIgnoreCase("Record created successfully.")) {
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/roleEmp";
			}
		else {
			model.addAttribute("res", res);
			model.addAttribute("insertDto", new Role_InsertDto());
			return "Role";
		}
	}

	
	@GetMapping("/empSignup")
	public String employeeSignup(Model model) {	
		model.addAttribute("insertDto", new EmployeeInsertDto());
		
		List<RoleModel> listRole = roleRepository.allRole();
		model.addAttribute("listRole", listRole);
		
		return "EmpSignup";
	}
	
	
	@PostMapping("/insertEmployee")
	public String insertEmployee(Model model,
			@Valid @ModelAttribute("insertDto") EmployeeInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {	
		
		List<RoleModel> listRole = roleRepository.allRole();
		model.addAttribute("listRole", listRole);
		
		if(result.hasErrors()) {
			model.addAttribute("listRole", listRole);
			return "EmpSignup";
		}
		
		String password;
	    try {
	        password = AES.encrypt(insertDto.getPassword());
	    } catch (Exception e) {
	        model.addAttribute("res", "Encryption failed");
	    	return "EmpSignup";
	    }
	    
	    String res = employeeRepository.insertEmployee(insertDto.getRole_id(),
	    		insertDto.getFirst_name(),
	    		insertDto.getLast_name(),
	    		insertDto.getEmail(),
	    		insertDto.getPhone(),
	    		password,
	    		insertDto.getAddress(),
	    		insertDto.getJoin_date(),
	    		insertDto.getStatus(),
	    		insertDto.getCreate_date());		
		
	    if(res != null &&
	    		 res.equalsIgnoreCase("Record created successfully.")) {
	      redirectAttributes.addFlashAttribute("res", res);
		  return "redirect:/empSignup";
	  }
	  else {
		  model.addAttribute("res", res);
		  model.addAttribute("insertDto", new EmployeeInsertDto());
		  return "EmpSignup"; 
	  }
	}
	
	@GetMapping("/empSignin")
	public String employeeSignin(Model model) {	
		model.addAttribute("loginDto", new Employee_loginDto());
		return "EmpSignin";
	}
	
	
	@PostMapping("/employeeLogin")
	public String employeeLogin(
	        Model model,
	        @Valid @ModelAttribute("loginDto") Employee_loginDto loginDto,
	        BindingResult result,
	        HttpSession session) {

	    if (result.hasErrors()) {
	        return "EmpSignin";
	    }

	    try {
	        String ePassword = AES.encrypt(loginDto.getPassword());

	        Map<String, String> res =
	                employeeRepository.loginEmployee( loginDto.getEmail(), ePassword );


	        if (res != null &&
	                res.get("result") != null &&
	                "Login successfully".equalsIgnoreCase(res.get("result"))) {

	                // first define it
	                String firstName = res.get("first_name");
	                String roleId = res.get("role_id");

	                
	                session.setAttribute("FirstName", firstName);
	                session.setAttribute("roleId", roleId);
	                session.setAttribute("Email", loginDto.getEmail());

	                if ("Ad100".equalsIgnoreCase(roleId) ||
	                    "Lb100".equalsIgnoreCase(roleId)) {

	                    return "redirect:/empDashboard";
	                }

	                else if ("Bk100".equalsIgnoreCase(roleId)) {

	                    return "redirect:/bookKeeperDashboard";
	                }

	                else {

	                    session.invalidate();

	                    model.addAttribute("res", "Invalid role");
	                    model.addAttribute("loginDto", new Employee_loginDto());

	                    return "EmpSignin";
	                }

	            } else {

	                model.addAttribute("res", "Invalid Email or Password");
	                model.addAttribute("loginDto", loginDto);

	                return "EmpSignin";
	            }
	    } catch (Exception e) {
	        model.addAttribute("res", "Login failed");
		    model.addAttribute("loginDto", loginDto);
	    }

	    return "EmpSignin";
	}
	
	@GetMapping("/employeeLogout")
	public String employeeLogout(HttpSession session) {
		session.invalidate();
		return "redirect:/empSignin";
	}
	

	@GetMapping("/bookKeeperLogout")
	public String bookKeeperLogout(HttpSession session) {
		session.invalidate();
		return "redirect:/empSignin";
	}
	
	
	
	@GetMapping("/empReset")
	public String empReset(Model model) {
		model.addAttribute("getIdDto", new Employee_GetIdDto());
		model.addAttribute("updateDto", new EmployeeUpdateDto());
		return "EmpReset";
	}
	
	@PostMapping("/searchEmp")
	public String searchEmployee(Model model,
			@Valid @ModelAttribute("getIdDto") Employee_GetIdDto getIdDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new EmployeeUpdateDto());
			return "EmpReset";
		}		
		
		try {
			List<EmployeeModel> employees = employeeRepository.getIdEmployee(getIdDto.getEmp_id());
			  if(employees == null || employees.isEmpty()) {
				 redirectAttributes.addFlashAttribute("res", "This id is not found.");
				  return "redirect:/empReset";
			  }
			  
			  EmployeeModel employee = employees.get(0);
			  EmployeeUpdateDto updateDto = new EmployeeUpdateDto();
			  
			  updateDto.setEmp_id(employee.getEmp_id());
			  updateDto.setRole_id(employee.getRole_id());
			  updateDto.setFirst_name(employee.getFirst_name());
			  updateDto.setLast_name(employee.getLast_name());
			  updateDto.setEmail(employee.getEmail());
			  updateDto.setPhone(employee.getPhone());
			  updateDto.setPassword(employee.getPassword());
			  updateDto.setAddress(employee.getAddress());
			  updateDto.setJoin_date(employee.getJoin_date());
			  updateDto.setStatus(employee.getStatus());
			  updateDto.setCreate_date(employee.getCreate_date());
			  
			  model.addAttribute("updateDto", updateDto);
			  model.addAttribute("res", "Employee found Successfully.");
			  return "EmpReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("getIdDto", new Employee_GetIdDto());
			model.addAttribute("updateDto", new EmployeeUpdateDto());
			model.addAttribute("res", "Search failed.");
			return "EmpReset";
		}		
	}
	
	@PostMapping("/updateEmp")
	public String updateEmp(Model model,
			@Valid @ModelAttribute("updateDto") EmployeeUpdateDto updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getIdDto", new Employee_GetIdDto());
			return "EmpReset";
		}
		
		try {
			String ePassword = AES.encrypt(updateDto.getPassword());
			updateDto.setPassword(ePassword);			
		}
		catch(Exception e) {
			model.addAttribute("res", "Encrypted Faild");
			model.addAttribute("getIdDto", new Employee_GetIdDto());
			return "EmpReset";
		}
		
		try {
			String res = employeeRepository.updateEmployee(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/empReset";
		}
		catch(Exception e) {
			model.addAttribute("res", "Failed to update.");
			model.addAttribute("updateDto", updateDto);
			model.addAttribute("getIdDto", new Employee_GetIdDto());
			return "EmpReset";
		}		
	}
	
	
	@PostMapping("/deleteEmp")
	public String deleteEmp(Model model,
			@RequestParam("emp_id") String emp_id,
			RedirectAttributes redirectAttributes) {
		
		try {
			String res = employeeRepository.deleteEmployee(emp_id);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/empReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Failed to Delete.");
			model.addAttribute("getIdDto", new Employee_GetIdDto());
			model.addAttribute("updateDto", new EmployeeUpdateDto());
			return "EmpReset";
		}
	}
	
	@GetMapping("/empDashboard")
	public String employeeDashboard(Model model) {
		
		List<EmployeeModel> empList = employeeRepository.allEmployee();
		model.addAttribute("empList", empList);
		
		return "EmployeeDashboard";
	}
	
	@GetMapping("/bookKeeperDashboard")
	public String bookKeeperDashboard(Model model) {
		
		List<BookModel> booksList = bookRepository.allBook();
		model.addAttribute("booksList", booksList);
		
		List<BookCategoryModel> bookCategoryList = bookCategoryRepository.bookCategoryAll();
		model.addAttribute("bookCategoryList", bookCategoryList);
		
		List<BookCopiesModel> bookCopyList =  bookCopiesRepository.copyAll();
		model.addAttribute("bookCopyList", bookCopyList);
		
		List<BookShelfModel> bookShelfList = bookShelfRepository.bookShelfAll();
		model.addAttribute("bookShelfList", bookShelfList);
		
		return "BookKeeperDashboard";
	}
	
	@GetMapping("/empReport")
	public String empReport() {
		return "EmpReport";
	}
	
	@GetMapping("/empBooks")
	public  String empBooks(Model model) {
		
		List<BookModel> booksList = bookRepository.allBook();
		model.addAttribute("booksList", booksList);
		
		return "EmpBook";
	}
	
	@GetMapping("/empBookCategory")
	public String empBookCategory(Model model) {

		List<BookCategoryModel> bookCategoryList = bookCategoryRepository.bookCategoryAll();
		model.addAttribute("bookCategoryList", bookCategoryList);
		
		return "EmpBookCategory";
	}
	
	@GetMapping("/empBookCopy")
	public String empBookCopy(Model model) {
		
		List<BookCopiesModel> bookCopyList =  bookCopiesRepository.copyAll();
		model.addAttribute("bookCopyList", bookCopyList);
		
		return "EmpBookCopy";
	}
	
	@GetMapping("/empBookShelf")
	public String empBookShelf(Model model) {
		
		List<BookShelfModel> bookShelfList = bookShelfRepository.bookShelfAll();
		model.addAttribute("bookShelfList", bookShelfList);
		return "EmpBookShelf";
	}
	
	@GetMapping("/empPublisher")
	public String empPublisher(Model model) {
		
		List<PublisherModel> publisherList = publisherRepository.publisherAll();
		model.addAttribute("publisherList", publisherList);
		return "EmpPublisher";
	}
	
	@GetMapping("/empReturn")
	public String empReturn(Model model) {
		
		List<ReturnModel> returnList = returnRepository.returnAll();
		model.addAttribute("returnList", returnList);
		return "EmpReturn";
	}
	
	@GetMapping("/empFine")
	public String empFine(Model model) {
		List<FineModel> fineList = fineRepository.allfine();
		model.addAttribute("fineList", fineList);
		return "EmpFine";
	}
	
	@GetMapping("/empNotification")
	public String empNotification(Model model) {
		model.addAttribute("insertDto", new Notification_insertDto());
		return "EmpNotification";
	}
	
	@PostMapping("/notificationAdd")
	public String notificationAdd(Model model,
			@Valid @ModelAttribute("insertDto") Notification_insertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
		  return "EmpNotification";
		}
		
		String res = notificationRepository.insertNotifi(insertDto.getMember_id(),
														insertDto.getTitle(), 
														insertDto.getMessage(), 
														insertDto.getNotification_type(),
														insertDto.getDate());
		
		   if(res != null && res.equalsIgnoreCase("Record created successfully.")) {
			   redirectAttributes.addFlashAttribute("res", res);
			   return "redirect:/empNotification";
		   }
		   else{
			 model.addAttribute("res", res);  
			 model.addAttribute("insertDto", new Notification_insertDto());
			 return "EmpNotification";
		   }		
		
	}
	
	
	
	
}
