package ISR.LibraryEast.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ISR.LibraryEast.dto.FineGetIdDto;
import ISR.LibraryEast.dto.FineInsertDto;
import ISR.LibraryEast.dto.FineUpdateDto;
import ISR.LibraryEast.model.FineModel;
import ISR.LibraryEast.repository.FineRepository;
import jakarta.validation.Valid;

@Controller
public class FineController {

	
	private  FineRepository  fineRepository;
	
	@GetMapping("/fine")
	public String fine(Model model) {
		model.addAttribute("insertDto", new FineInsertDto());
		model.addAttribute("getIdDto", new FineGetIdDto());
		model.addAttribute("updateDto", new FineUpdateDto());
		return "Fine";
	}
	
	
	@PostMapping("/fineAdd")
	public String fineAdd(Model model,
			@Valid @ModelAttribute("insertDto") FineInsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getIdDto", new FineGetIdDto());
			model.addAttribute("updateDto", new FineUpdateDto());
			return "Fine";
		}
		
		String res = fineRepository.insertFine(insertDto.getBorrow_id(),
												insertDto.getAdditional_day(),
												insertDto.getPerday_amount(), 
												insertDto.getReason(), 
												insertDto.getPaid_status(), 
												insertDto.getDate());
		
		
				if(res != null && res.equalsIgnoreCase("Recored successfully Created.")) {
					redirectAttributes.addFlashAttribute("res", res);
					return "redirect:/fine";
				}
				else {
					model.addAttribute("res", res);
					model.addAttribute("insertDto", new FineInsertDto());
					model.addAttribute("getIdDto", new FineGetIdDto());
					model.addAttribute("updateDto", new FineUpdateDto());
				    return "Fine";
				}
	}
	
	@PostMapping("/searchFine")
	public String searchFine(Model model,
			@Valid @ModelAttribute("getIdDto") FineGetIdDto getIdDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		 if(result.hasErrors()) {
			 model.addAttribute("insertDto", new FineInsertDto());
			 model.addAttribute("updateDto", new FineUpdateDto());
			  return "Fine"; 
		 }
		 
		 try {
			 List<FineModel> fines = fineRepository.getIdFine(getIdDto.getFine_id());
			 
			   if(fines ==null || fines.isEmpty()) {
				   redirectAttributes.addAttribute("res", "This id is not found.");
				   return "redirect:/fine";
			   }
			   
			   FineModel fine = fines.get(0);
			   FineUpdateDto updateDto = new FineUpdateDto();
			   
			   
			   updateDto.setFine_id(fine.getFine_id());
			   updateDto.setBorrow_id(fine.getBorrow_id());
			   updateDto.setAdditional_day(fine.getAdditional_day());
			   updateDto.setPerday_amount(fine.getPerday_amount());
			   updateDto.setFine_amount(fine.getFine_amount());
			   updateDto.setReason(fine.getReason());
			   updateDto.setPaid_status(fine.getPaid_status());
			   updateDto.setDate(fine.getDate());
			   
			   model.addAttribute("updateDto", updateDto);
			   return "Fine";
		 }
		 
		 catch(Exception e) {
			 e.printStackTrace();
			 model.addAttribute("res","This ID is not found.");
				model.addAttribute("insertDto", new FineInsertDto());
				model.addAttribute("getIdDto", new FineGetIdDto());
				model.addAttribute("updateDto", new FineUpdateDto());
			    return "Fine";
		 }

	}
	
	
	@PostMapping("/updateFine")
	public String updateFine(Model model,
			@Valid @ModelAttribute("updateDto") FineUpdateDto updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		 if(result.hasErrors()) {
			 model.addAttribute("insertDto", new FineInsertDto());
			 model.addAttribute("getIdDto", new FineGetIdDto());
			  return "Fine"; 
		 }
		
		 try {
             String res = fineRepository.updateFine(updateDto);
             redirectAttributes.addFlashAttribute("res", res);
             return "redirect:/fine";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 model.addAttribute("res","Failed to Update.");
			 model.addAttribute("insertDto", new FineInsertDto());
			 model.addAttribute("getIdDto", new FineGetIdDto());
			 model.addAttribute("updateDto", new FineUpdateDto());
			 return "Fine";
		 }

	}
	
	
	@PostMapping("/deleteFine")
	public String deleteFine(Model model,
			@RequestParam("fine_id") String fine_id,
			RedirectAttributes redirectAttributes) {
		
		try {
			String res = fineRepository.deleteFine(fine_id);
			redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/fine";
		}
		catch(Exception e) {
			model.addAttribute("res", "Failed to delete.");
			return "Fine";
		}
	}
	
	
	
	
}
