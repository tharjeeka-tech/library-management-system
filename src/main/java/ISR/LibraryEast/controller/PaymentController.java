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

import ISR.LibraryEast.dto.PaymentInsertDto;
import ISR.LibraryEast.dto.PaymentUpdateDto;
import ISR.LibraryEast.dto.Payment_getIdDto;
import ISR.LibraryEast.model.PaymentModel;
import ISR.LibraryEast.repository.PaymentRepository;
import jakarta.validation.Valid;

@Controller
public class PaymentController {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	
	@GetMapping("/payment")
	public String payment(Model model) {
		model.addAttribute("insertDto", new PaymentInsertDto());
		model.addAttribute("getIdDto", new Payment_getIdDto());
		model.addAttribute("updateDto", new PaymentUpdateDto());
		return "Payment";
	}

	
	@PostMapping("/paymentAdd")
	public String paymentAdd(Model model,
			@Valid @ModelAttribute("insertDto") PaymentInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getIdDto", new Payment_getIdDto());
			model.addAttribute("updateDto", new PaymentUpdateDto());
			return "Payment";
		}
		
		String res = paymentRepository.insertPayment(insertDto.getFine_id(),
				insertDto.getAmount(),
				insertDto.getPayment_method(),
				insertDto.getDate());
		
		    if(res !=null && res.equalsIgnoreCase("Record successfully created.")) {
		    	redirectAttributes.addFlashAttribute("res", res);
		    	return "redirect:/payment";
		    }
		    else {
		    	model.addAttribute("res", res);
		    	model.addAttribute("insertDto", new PaymentInsertDto());
		    	model.addAttribute("getIdDto", new Payment_getIdDto());
				model.addAttribute("updateDto", new PaymentUpdateDto());
				return "Payment";
		    }		    
	}
	
	
	@PostMapping("/searchPayment")
	public String searchPayment(Model model,
			@Valid @ModelAttribute("getIdDto") Payment_getIdDto getIdDto,
			BindingResult result ,RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("insertDto", new PaymentInsertDto());
			model.addAttribute("updateDto", new PaymentUpdateDto());
			return "Payment";
		}
		
		try {
			List<PaymentModel> payments = paymentRepository.getIdPayment(getIdDto.getPayment_id());
			    if(payments == null || payments.isEmpty()) {
			    	redirectAttributes.addAttribute("res", "This id is not found");
			    	return "redirect:/payment";
			    }
			    
			PaymentModel payment = payments.get(0);
			PaymentUpdateDto updateDto = new PaymentUpdateDto();
			
			updateDto.setPayment_id(payment.getPayment_id());
			updateDto.setFine_id(payment.getFine_id());
			updateDto.setAmount(payment.getAmount());
			updateDto.setPayment_method(payment.getPayment_method());
			updateDto.setDate(payment.getDate());
			
			model.addAttribute("updateDto", updateDto);
			model.addAttribute("res", "Details loaded successfully.");
			return "Payment";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("insertDto", new PaymentInsertDto());
	    	model.addAttribute("getIdDto", new Payment_getIdDto());
			model.addAttribute("updateDto", new PaymentUpdateDto());
			return "Payment";
		}

	}
	
	@PostMapping("/updatePayment")
	public String updatePayment(Model model ,
			@Valid @ModelAttribute("updateDto") PaymentUpdateDto updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("insertDto", new PaymentInsertDto());
	    	model.addAttribute("getIdDto", new Payment_getIdDto());
			return "Payment";
		}
		
		try {
           String res = paymentRepository.updatePayment(updateDto);
           redirectAttributes.addFlashAttribute("res", res);
           return "redirect:/payment";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Failed to updated.");
			model.addAttribute("insertDto", new PaymentInsertDto());
	    	model.addAttribute("getIdDto", new Payment_getIdDto());
			model.addAttribute("updateDto", new PaymentUpdateDto());
			return "Payment";		
		}
	}
	
	
	@PostMapping("/deletePayment")
	public String deletePayment(Model model,
			@RequestParam("payment_id") String payment_id ,
			RedirectAttributes redirectAttributes) {
		
		try {
			String res = paymentRepository.deletePayment(payment_id);
			redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/payment";
		}
		catch(Exception e) {
			model.addAttribute("res", "Failed to Delete.");
			return "Payment";	
		}
	}
	
	
	@GetMapping("/offlinePayment")
	public String offlinePayment() {
		return "OfflinePayment";
	}
}
