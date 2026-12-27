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

import ISR.LibraryEast.dto.MemberInsertDto;
import ISR.LibraryEast.dto.MemberType_insertDto;
import ISR.LibraryEast.dto.MemberUpdateDto;
import ISR.LibraryEast.dto.Member_getIdDto;
import ISR.LibraryEast.dto.Member_loginDto;
import ISR.LibraryEast.model.BookCategoryModel;
import ISR.LibraryEast.model.BookModel;
import ISR.LibraryEast.model.MemberModel;
import ISR.LibraryEast.model.MemberTypeModel;
import ISR.LibraryEast.repository.BookCategoryRepository;
import ISR.LibraryEast.repository.BookRepository;
import ISR.LibraryEast.repository.MemberRepository;
import ISR.LibraryEast.repository.MemberTypeRepository;
import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class MemberController {
	
	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private  MemberTypeRepository  memberTypeRepository;
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private BookCategoryRepository bookCategoryRepository;
	
	
	
	/*--------member type--------*/
	
	@GetMapping("/memberType")
	public String memberType(Model model) {
		model.addAttribute("insertDto", new MemberType_insertDto());
		
		List<MemberTypeModel>  listMemType = memberTypeRepository.allMemType();
		model.addAttribute("listMemType", listMemType);
		
		return "MemberType";
	}
	
	@PostMapping("/memberTypeInsert")
	public String memberTypeInsert(Model model,
			@Valid @ModelAttribute("insertDto") MemberType_insertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		List<MemberTypeModel>  listMemType = memberTypeRepository.allMemType();
		
		if(result.hasErrors()) {
			model.addAttribute("listMemType", listMemType);			
			return "MemberType";		
	    	}
		
		String res = memberTypeRepository.insertMemberType(insertDto.getMemberType_id(),
				insertDto.getMem_type(),
				insertDto.getMaximum_book(),
				insertDto.getLoan_periods(),
				insertDto.getFine_perDay());
		
		   if(res !=null && res.equalsIgnoreCase("Record created successfully.") ) {
			   redirectAttributes.addFlashAttribute("res", res);
			   return "redirect:/memberType";
		   }
		   else {
			  model.addAttribute("res", res); 
			  model.addAttribute("insertDto", new MemberType_insertDto());
			  model.addAttribute("listMemType", listMemType);	
				return "MemberType";
		   }
	}

	
	/*---------member---------*/
	
	@GetMapping("/member")
	public String member(Model model) {
		
		List<MemberTypeModel> listMemberType = memberTypeRepository.allMemType();
		model.addAttribute("listMemberType", listMemberType);
		model.addAttribute("insertDto", new MemberInsertDto());
		
		return "MemberSignup";
	}
	
	
	@PostMapping("/memberInsert")
	public String memberInsert(Model model,
			@Valid @ModelAttribute("insertDto") MemberInsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		List<MemberTypeModel> listMemberType = memberTypeRepository.allMemType();
		
		if(result.hasErrors()) {
			model.addAttribute("listMemberType", listMemberType);
		return	"MemberSignup";
		}
		
			String password;
			   try {
				   password =  AES.encrypt(insertDto.getPassword());							   

				    System.out.println("SIGNUP ORIGINAL = " + insertDto.getPassword());
				    System.out.println("SIGNUP ENCRYPTED = " + password);
				    System.out.println("SIGNUP EMAIL = [" + insertDto.getEmail() + "]");
			   }
			   catch(Exception e) {
				   model.addAttribute("res", "Encrypted Failed.");
				   return "MemberSignup";
			   }
			   
		String res = memberRepository.insertMember(insertDto.getMem_type(),
				insertDto.getFirst_name(),
				insertDto.getLast_name(),
				insertDto.getEmail(),
				insertDto.getPhone(),
				password,
				insertDto.getDob(),
				insertDto.getGender(),
				insertDto.getAddress(),
				insertDto.getRegistration_date(), 
				insertDto.getExpiry_date(), 
				insertDto.getStatus(), 
				insertDto.getCreate_at());
		   
		  if(res !=null && res.equalsIgnoreCase("Record successfully created.")) {
			  redirectAttributes.addFlashAttribute("res", res);
			  return "redirect:/member";
		  }
		  else {
			  model.addAttribute("res", res);
			  model.addAttribute("listMemberType", listMemberType);
			  model.addAttribute("insertDto", new MemberInsertDto());
			  return "MemberSignup"; 
		  }
	}
	
	@GetMapping("/memSignin")
	public String memSignin(Model model) {
		model.addAttribute("loginDto", new Member_loginDto());
		return "MemberSignin";
	}
	
	@PostMapping("/memLogin")
	public String memLogin(Model model, 
			@Valid @ModelAttribute("loginDto") Member_loginDto loginDto,
			BindingResult result , HttpSession session) {
		
		if(result.hasErrors()) {
			return "MemberSignin";
		}
		
		try {
			String mPassword = AES.encrypt(loginDto.getPassword());
			
			System.out.println("LOGIN ORIGINAL = " + loginDto.getPassword());
			System.out.println("LOGIN ENCRYPTED = " + mPassword);		
			System.out.println("LOGIN EMAIL = [" + loginDto.getEmail() + "]");
			
			Map<String, String> res = memberRepository.loginMember(loginDto.getEmail(), mPassword);
			
			System.out.println("LOGIN RESULT = " + res);
			
			 if(res !=null && res.get("result") !=null &&
					 res.get("result").equalsIgnoreCase("Login Successfully.")) {
				 
				 session.setAttribute("FirstName", res.get("first_name"));
		            session.setAttribute("Email", loginDto.getEmail());
				 
				 return "redirect:/memDashboard";				 
			 }
			  model.addAttribute("res", "Invalid Email or Password");
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("loginDto", loginDto);
			model.addAttribute("res", "Failed to login.");
		}
		
		return "MemberSignin";
	}
	
	@GetMapping("/memberLogout")
	public String memberLogout(HttpSession session) {
		session.invalidate();
		return "redirect:/memSignin";
	}
	
	
	
	@GetMapping("/memberReset")
	public String memberReset(Model model) {
		model.addAttribute("getIdDto", new Member_getIdDto());
		model.addAttribute("updateDto", new MemberUpdateDto());
		return "MemberReset";
	}
	
	@PostMapping("/searchMember")
	public String searchMember(Model model,
			@Valid @ModelAttribute("getIdDto") Member_getIdDto getIdDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new MemberUpdateDto());
			return "MemberReset";
		}
		
		try {
			List<MemberModel> members = memberRepository.getIdMember(getIdDto.getMember_id());
			
			     if(members == null || members.isEmpty()) {
			    	 redirectAttributes.addAttribute("res", "This id is not found.");
			    	 return "redirect:/memberReset";
			     }
			     
			   MemberModel member = members.get(0);
			   MemberUpdateDto updateDto = new MemberUpdateDto();
			   
			   updateDto.setMember_id(member.getMember_id());
			   updateDto.setMem_type(member.getMem_type());
			   updateDto.setFirst_name(member.getFirst_name());
			   updateDto.setLast_name(member.getLast_name());
			   updateDto.setEmail(member.getEmail());
			   updateDto.setPhone(member.getPhone());
			   updateDto.setPassword(member.getPassword());
			   updateDto.setDob(member.getDob());
			   updateDto.setGender(member.getGender());
			   updateDto.setAddress(member.getAddress());
			   updateDto.setRegistration_date(member.getRegistration_date());
			   updateDto.setExpiry_date(member.getExpiry_date());
			   updateDto.setStatus(member.getStatus());
			   updateDto.setCreate_at(member.getCreate_at());
			   
			   model.addAttribute("res", "Member found successfully");
			   model.addAttribute("updateDto", updateDto);
				return "MemberReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			 model.addAttribute("res", "Failed to found");
			 model.addAttribute("updateDto", new MemberUpdateDto());
			 model.addAttribute("getIdDto", new Member_getIdDto());
			return "MemberReset";
		}
		
	}
	
	
	@PostMapping("/memberUpdate")
	public String memberUpdate(Model model,
			@Valid @ModelAttribute("updateDto") MemberUpdateDto updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getIdDto", new Member_getIdDto());
			return "MemberReset";
		}
		
		try {
			String mPassword = AES.encrypt(updateDto.getPassword());
			updateDto.setPassword(mPassword);
		}
		catch(Exception e) {
			model.addAttribute("res", "Password Encrypted Failed");
			model.addAttribute("getIdDto", new Member_getIdDto());
			return "MemberReset";
		}
		
		
		try {
			String res = memberRepository.UpdateMember(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/memberReset";
		}
		catch(Exception e) {
             model.addAttribute("res", "Failed to Update."); 
             model.addAttribute("getIdDto", new Member_getIdDto());
     		model.addAttribute("updateDto", new MemberUpdateDto());
			return "MemberReset";
		}	
	}
	
	
	@PostMapping("/memberDelete")
	public String memberDelete(Model model,
			@RequestParam("member_id") String member_id,
			RedirectAttributes redirectAttributes) {
		
		try {
			String res = memberRepository.deleteMember(member_id);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/memberReset";
		}
		catch(Exception e){
			model.addAttribute("res", "Failed to delete.");
			return "MemberReset";
			
		}
		
	}
	
	

	@GetMapping("/memDashboard")
	public String memDashboard(Model model) {
		List<BookCategoryModel> bookCategoryList = bookCategoryRepository.bookCategoryAll();
		model.addAttribute("bookCategoryList", bookCategoryList);
		
		List<BookModel> booksList = bookRepository.allBook();
		model.addAttribute("booksList", booksList);
		return "MemberDashboard";
	}
	
	
	@GetMapping("/empEnquery")
	public String empEnquery() {
		return "EmpEnquery";
	}
	
}



