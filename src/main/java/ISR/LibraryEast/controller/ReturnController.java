package ISR.LibraryEast.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ISR.LibraryEast.dto.Return_InsertDto;
import ISR.LibraryEast.repository.ReturnRepository;
import jakarta.validation.Valid;

@Controller
public class ReturnController {
	
	private ReturnRepository returnRepository;
	
	
	@GetMapping("/returnBook")
	  public String returnBook(Model model) {
		  model.addAttribute("insertDto", new Return_InsertDto());
		  return "ReturnBook";
	  }
	
	@PostMapping("/returnAdd")
	public String returnAdd(Model model,
			@Valid @ModelAttribute("insertDto") Return_InsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			  return "ReturnBook";
		}
		
		String res = returnRepository.insertReturn(insertDto.getBorrow_id(),
												insertDto.getReceived_by(),
												insertDto.getReturn_date(),
												insertDto.getBook_condition(),
												insertDto.getRemark());
		
		      if(res !=null && res.equalsIgnoreCase("Record successfully created.")) {
		    	  redirectAttributes.addFlashAttribute("res", res);
		    	  return "redirect:/returnBook";
		      }
		      else {
		    	  model.addAttribute("res", res);
		    	  model.addAttribute("insertDto", new Return_InsertDto());
				  return "ReturnBook"; 
		      }
	}
}
