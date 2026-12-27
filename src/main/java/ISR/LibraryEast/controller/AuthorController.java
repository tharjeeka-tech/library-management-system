package ISR.LibraryEast.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ISR.LibraryEast.dto.AuthorInsertDto;
import ISR.LibraryEast.model.AuthorModel;
import ISR.LibraryEast.repository.AuthorRepository;
import jakarta.validation.Valid;

@Controller
public class AuthorController {
	
	@Autowired
	private AuthorRepository authorRepository;
	
	
	@GetMapping("/author")
	public String  author(Model model) {
		model.addAttribute("insertDto", new AuthorInsertDto());
		
		List<AuthorModel> listAuthor = authorRepository.authorAll();
		model.addAttribute("listAuthor", listAuthor);
		return "Author";
	}

	@PostMapping("/authorInsert")
	public String authorInsert(Model model,
			@Valid @ModelAttribute("insertDto") AuthorInsertDto insertDto,
			BindingResult result) {
		List<AuthorModel> listAuthor = authorRepository.authorAll();
		
		if(result.hasErrors()) {
			model.addAttribute("listAuthor", listAuthor);
			return "Author";	
		}		
		
		String res = authorRepository.insertAuthor(insertDto.getAuthor_id(),
				insertDto.getAuthor_name(),
				insertDto.getCountry(),
				insertDto.getBiography());
		
		if (res != null && !res.isEmpty()) {
			System.out.println("Success");
		    return "redirect:/author";
		}
		else {		
			System.out.println("Insert failed");
		model.addAttribute("res", "Registration failed");
		return "Author";
		}	
	}
	
}
