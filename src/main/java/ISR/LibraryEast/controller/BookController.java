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

import ISR.LibraryEast.dto.BookCategorty_InsertDto;
import ISR.LibraryEast.dto.BookCopies_InsertDto;
import ISR.LibraryEast.dto.BookInsertDto;
import ISR.LibraryEast.dto.BookShelf_insertDto;
import ISR.LibraryEast.model.AuthorModel;
import ISR.LibraryEast.model.BookCategoryModel;
import ISR.LibraryEast.model.BookCopiesModel;
import ISR.LibraryEast.model.BookModel;
import ISR.LibraryEast.model.BookShelfModel;
import ISR.LibraryEast.model.PublisherModel;
import ISR.LibraryEast.repository.AuthorRepository;
import ISR.LibraryEast.repository.BookCategoryRepository;
import ISR.LibraryEast.repository.BookCopiesRepository;
import ISR.LibraryEast.repository.BookRepository;
import ISR.LibraryEast.repository.BookShelfRepository;
import ISR.LibraryEast.repository.PublisherRepository;
import jakarta.validation.Valid;

@Controller
public class BookController {
	
	@Autowired
	private BookCategoryRepository bookCategoryRepository;
	
	@Autowired
	private BookCopiesRepository bookCopiesRepository;
	
	@Autowired
	private BookShelfRepository bookShelfRepository;
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private AuthorRepository authorRepository;
	
	@Autowired
	private PublisherRepository publisherRepository;
	
	/*------------category-------------*/
	
	@GetMapping("/bookCategory")
	public String bookCategory(Model model) {
		
		List<BookCategoryModel> listCategory = bookCategoryRepository.bookCategoryAll();
		model.addAttribute("listCategory", listCategory);
		model.addAttribute("insertDto", new BookCategorty_InsertDto());
		return "BookCategory";
	}

	@PostMapping("/bookCategoryInsert")
	public String bookCategoryInsert(Model model,
			@Valid @ModelAttribute("insertDto") BookCategorty_InsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		List<BookCategoryModel> listCategory = bookCategoryRepository.bookCategoryAll();
		
		if(result.hasErrors()) {
			model.addAttribute("listCategory", listCategory);
			return "BookCategory";
		}
		
		String res = bookCategoryRepository.insertBookCategory(insertDto.getCategory_id(), 
																insertDto.getCategory_name(),
																insertDto.getDescription(),
																insertDto.getStatus());
		  
		    if(res !=null &&  res.equalsIgnoreCase("Record created successfully.")) {
			    redirectAttributes.addAttribute("res", res);
			    return "redirect:/bookCategory";
		    }
		    else {
			   model.addAttribute("res", res);
			   model.addAttribute("insertDto", new BookCategorty_InsertDto());
			   model.addAttribute("listCategory", listCategory);
			   return "BookCategory";
		   }
	}
	
	/*------------copy-------------*/
	
	@GetMapping("/bookcopy")
	public String bookCopy(Model model) {		
		
		List<BookShelfModel> listShelf = bookShelfRepository.bookShelfAll();
		model.addAttribute("listShelf", listShelf);
		
		List<BookModel> listBook = bookRepository.allBook();
		model.addAttribute("listBook", listBook);

		List<BookCopiesModel> listCopy = bookCopiesRepository.copyAll();
		model.addAttribute("listCopy", listCopy);
		model.addAttribute("insertDto", new BookCopies_InsertDto());
		return "BookCopy";
	}
	
	@PostMapping("/bookCopyInsert")
	public String bookCopyInsert(Model model,
			@Valid @ModelAttribute("insertDto") BookCopies_InsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		List<BookCopiesModel> listCopy = bookCopiesRepository.copyAll();
		List<BookShelfModel> listShelf = bookShelfRepository.bookShelfAll();
		List<BookModel> listBook = bookRepository.allBook();

		if(result.hasErrors()) {
			model.addAttribute("listCopy", listCopy);
			model.addAttribute("listShelf", listShelf);
			model.addAttribute("listBook", listBook);
			return "BookCopy";
		}
		
		String res = bookCopiesRepository.insertBookCopy(insertDto.getCopy_id(),
				insertDto.getShelf_id(),
				insertDto.getBook_id(),
				insertDto.getBook_condition(),
				insertDto.getPurchase_date(),
				insertDto.getPrice(),
				insertDto.getStatus());

		if(res !=null &&  res.equalsIgnoreCase("Record created successfully.")) {
			redirectAttributes.addAttribute("res", res);
			return "redirect:/bookcopy";
			
		}
		else {
			model.addAttribute("res", res);
			model.addAttribute("insertDto", new BookCopies_InsertDto());
			model.addAttribute("listCopy", listCopy);
			model.addAttribute("listShelf", listShelf);
			model.addAttribute("listBook", listBook);
			return "BookCopy";
		}
	}
	
	/*------------shelf-------------*/
	
	@GetMapping("/bookShelf")
	public String bookShelf(Model model) {
		
		List<BookShelfModel> listShelf = bookShelfRepository.bookShelfAll();
		model.addAttribute("listShelf", listShelf);
		model.addAttribute("insertDto", new BookShelf_insertDto());
		return "BookShelf";
	}
	
	@PostMapping("/bookShelfInsert")
	public String bookShelfInsert(Model model,
			@Valid @ModelAttribute("insertDto") BookShelf_insertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		List<BookShelfModel> listShelf = bookShelfRepository.bookShelfAll();
		
		  if(result.hasErrors()) {
			  model.addAttribute("listShelf", listShelf);
			  return "BookShelf";
		  }
		
		  String res = bookShelfRepository.insertBookShelf(insertDto.getShelf_id(),
														  insertDto.getShelf_row(),
														  insertDto.getTitle(), 
														  insertDto.getLanguage());
		  
		     if(res !=null &&  res.equalsIgnoreCase("Record created successfully.")) {
		    	  redirectAttributes.addAttribute("res", res);
		    	  return "redirect:/bookShelf";
		     }
		     else {
		    	 model.addAttribute("res", res);
		    	 model.addAttribute("insertDto", new BookShelf_insertDto());
		    	 model.addAttribute("listShelf", listShelf); 
		 		return "BookShelf";
		     }
	}
	
	/*------------books------------*/
	
	@GetMapping("/book")
	public String book(Model model) {
		model.addAttribute("insertDto", new BookInsertDto());
		
		List<BookModel> listBook = bookRepository.allBook();
		model.addAttribute("listBook", listBook);
		
		List<AuthorModel> listAuthor = authorRepository.authorAll();
		model.addAttribute("listAuthor", listAuthor);
		
		List<PublisherModel> listPublisher = publisherRepository.publisherAll();
		model.addAttribute("listPublisher", listPublisher);
		return "Book";
	}
	
	@PostMapping("/bookInsert")
	public String bookInsert(Model model,
			@Valid @ModelAttribute("insertDto") BookInsertDto insertDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		List<AuthorModel> listAuthor = authorRepository.authorAll();
		List<PublisherModel> listPublisher = publisherRepository.publisherAll();
		List<BookCategoryModel> listCategory = bookCategoryRepository.bookCategoryAll();
		
		if(result.hasErrors()) {
			model.addAttribute("listAuthor", listAuthor);
			model.addAttribute("listPublisher", listPublisher);
			model.addAttribute("listCategory", listCategory);
			return "Book";
		}
		
		String res = bookRepository.insertBook(insertDto.getCategory(),
				insertDto.getTitle(),
				insertDto.getAuthor(),
				insertDto.getPublisher(), 
				insertDto.getEdition(), 
				insertDto.getLanguage(),
				insertDto.getPublication_year(), 
				insertDto.getDescription(), 
				insertDto.getCover_image(),
				insertDto.getAdd_at());
		
		System.out.print(res);
		
		  if(res !=null &&  res.equalsIgnoreCase("Record created successfully.")) {
			  redirectAttributes.addAttribute("res", res);
			  return "redirect:/book";
		  }
		  else {
			  model.addAttribute("res", res);
			  model.addAttribute("insertDto", new BookInsertDto());
			  model.addAttribute("listAuthor", listAuthor);
				model.addAttribute("listPublisher", listPublisher);
				model.addAttribute("listCategory", listCategory);
				return "Book";
		  }
	}
	
}
