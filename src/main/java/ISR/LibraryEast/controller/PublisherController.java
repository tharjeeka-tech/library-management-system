package ISR.LibraryEast.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ISR.LibraryEast.dto.Publisher_InsertDto;
import ISR.LibraryEast.model.PublisherModel;
import ISR.LibraryEast.repository.PublisherRepository;
import jakarta.validation.Valid;

@Controller
public class PublisherController {
	
	@Autowired
	private PublisherRepository publisherRepository;
	
	
	@GetMapping("/publisher")
	public String publisher(Model model) {
		
		List<PublisherModel> listPublisher = publisherRepository.publisherAll();
		model.addAttribute("listPublisher", listPublisher);
		model.addAttribute("insertDto", new Publisher_InsertDto());
		return "Publisher";
	}

	@PostMapping("/publisherInsert")
	public String publisherInsert(Model model,
			@Valid @ModelAttribute("insertDto") Publisher_InsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		List<PublisherModel> listPublisher = publisherRepository.publisherAll();
		
		if(result.hasErrors()) {
			model.addAttribute("listPublisher", listPublisher);			
			return "Publisher";
		}
		
		String res = publisherRepository.insertPublisher(insertDto.getPublisher_name(),
				insertDto.getAddress(),
				insertDto.getPhone(),
				insertDto.getEmail());
		  System.out.print(res);
		
		  if(res !=null && res.toLowerCase().contains("Record created successfully")) {
			  redirectAttributes.addAttribute("res", res);
			  return "redirect:/publisher";
		  }
		  else {
			  model.addAttribute("res", res);
			  model.addAttribute("insertDto", new Publisher_InsertDto());
			
				return "Publisher";
		  }
	}
	
}
