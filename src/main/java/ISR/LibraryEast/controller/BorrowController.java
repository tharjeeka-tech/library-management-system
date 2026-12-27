package ISR.LibraryEast.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ISR.LibraryEast.dto.BorrowGetIdDto;
import ISR.LibraryEast.dto.BorrowInsertDto;
import ISR.LibraryEast.dto.BorrowUpdateDto;
import ISR.LibraryEast.model.BorrowModel;
import ISR.LibraryEast.model.EmployeeModel;
import ISR.LibraryEast.repository.BorrowRepository;
import ISR.LibraryEast.repository.EmployeeRepository;
import jakarta.validation.Valid;

@Controller
public class BorrowController {
	
	@Autowired
	private  BorrowRepository borrowRepository;
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@GetMapping("/borrow")
	public String borrow(Model model) {
		model.addAttribute("insertDto", new BorrowInsertDto());
		
		List<BorrowModel> listBorrow = borrowRepository.allBorrow();
		model.addAttribute("listBorrow", listBorrow);
		
		List<EmployeeModel> listEmployee = employeeRepository.allEmployee();
		model.addAttribute("listEmployee", listEmployee);
		return "Borrow";
	}

	@PostMapping("/borrowInsert")
	public String borrowInsert(Model model,
			@Valid @ModelAttribute("insertDto") BorrowInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		List<BorrowModel> listBorrow = borrowRepository.allBorrow();
		List<EmployeeModel> listEmployee = employeeRepository.allEmployee();
		
		if(result.hasErrors()) {
			model.addAttribute("listBorrow", listBorrow);
			model.addAttribute("listEmployee", listEmployee);
			return "Borrow";
		}
		
		String res = borrowRepository.insertBorrow(insertDto.getMember_id(),
													insertDto.getCopy_id(),
													insertDto.getIssued_by(),
													insertDto.getIssued_date(),
													insertDto.getStatus());
		
		  if(res !=null && res.equalsIgnoreCase("Record successfully created.")) {
			  redirectAttributes.addFlashAttribute("res", res);
			  return "/borrow";
		  }
		  else {
		  
		  model.addAttribute("res", res);
		  model.addAttribute("insertDto", new BorrowInsertDto());
		  model.addAttribute("listBorrow", listBorrow);
		  model.addAttribute("listEmployee", listEmployee);
		  return "Borrow";
		  }
	}
	
	@GetMapping("/borrowReset")
	public String borrowReset(Model model) {
		model.addAttribute("getIdDto", new BorrowGetIdDto());
		model.addAttribute("updateDto", new BorrowUpdateDto());
		return "BorrowReset";
	}
	
	@PostMapping("/searchBorrow")
	public String searchBorrow(Model model,
			@Valid @ModelAttribute("getIdDto") BorrowGetIdDto getIdDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new BorrowUpdateDto());
			return "BorrowReset";
		}
		
		try {
			List<BorrowModel> borrows = borrowRepository.getIdBorrow(getIdDto.getBorrow_id());
			
			   if(borrows == null || borrows.isEmpty()) {
				   redirectAttributes.addAttribute("res", "the Id is not found.");
				   return "redirect:/borrowReset";
			   }
			   
			   BorrowModel borrow = borrows.get(0);
			   BorrowUpdateDto updateDto = new BorrowUpdateDto();
			   
			   updateDto.setBorrow_id(borrow.getBorrow_id());
			   updateDto.setMember_id(borrow.getMember_id());
			   updateDto.setCopy_id(borrow.getCopy_id());
			   updateDto.setIssued_by(borrow.getIssued_by());
			   updateDto.setIssued_date(borrow.getIssued_date());
			   updateDto.setStatus(borrow.getStatus());
			   
			   model.addAttribute("updateDto", updateDto);
			   model.addAttribute("res", "Borrow details loaded successfully");
			   return "BorrowReset";
		}
		catch(Exception e) {
			model.addAttribute("res", "This id not found");
			model.addAttribute("getIdDto", new BorrowGetIdDto());
			model.addAttribute("updateDto", new BorrowUpdateDto());
			return "BorrowReset";
		}
	}
	
	@PostMapping("/updateBorrow")
	public String updateBorrow(Model model,
			@Valid @ModelAttribute("updateDto") BorrowUpdateDto updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new BorrowUpdateDto());
			return "BorrowReset";
		}
		
		
		try {
			String res = borrowRepository.updateBorrow(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/borrowReset";
		}
		catch(Exception e) {
			model.addAttribute("res", "Successfully Uploaded");
			model.addAttribute("getIdDto", new BorrowGetIdDto());
			model.addAttribute("updateDto", new BorrowUpdateDto());
			return "BorrowReset";
		}
	}
	
	@PostMapping("/deleteBorrow")
	public String deleteBorrow(Model model,
			@RequestParam("borrow_id") String borrow_id,
			RedirectAttributes redirectAttributes) {
		
		try {
			String res = borrowRepository.deleteBorrow(borrow_id);
		  redirectAttributes.addFlashAttribute("res", res);
		  return "redirect:/borrowReset";
		}
		catch(Exception e) {
			
                 model.addAttribute("res", "This id is not found");
                  return "BorrowReset";
		}
	}
	
}





