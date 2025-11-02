package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.service.BookService;

@RestController
@RequestMapping("/books") // base URL for all endpoints
public class BookController {

	@Autowired
	private BookService bookService;

	// Insert a record
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
	}

	// Save All Books
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBook(@RequestBody List<Book> books) {
		return bookService.saveAllBook(books);
	}

	// Fetch all records
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
		return bookService.getAllBooks();
	}

	// Fetch record by ID
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {
		return bookService.getBookById(id);
	}

	//Update a Record
	@PutMapping("/book")
	public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {
		return bookService.updateBook(book);
	}


	//Delete a Record
	@DeleteMapping("/book/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
		return bookService.deleteBook(id);
	}
	
//--------------------------------------------------------------------------------------------------------------------
	//Custom Method in Repository Using Naming Convention


	//Fetch the book by author 
	@GetMapping("/book/author/{author}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author){
		return bookService.getBookByAuthor(author);
	}

	//Fetch the book by author and genre
	//		@GetMapping("/book/{author}/{genre}")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthorAndGenre(@PathVariable String author, @PathVariable String genre){
	//			List<Book> books = bookRepository.findByAuthorAndGenre(author,genre);
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("Books by author '" + author + "' and genre '" + genre + "' retrieved successfully.");
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("No books found for author: '" + author + "' and genre: '" + genre + "'.");
	//			}
	//		}

	//Fetch the book by price greater than a value
	//		@GetMapping("/book/greaterprice/{price}")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookPriceGreaterThan(@PathVariable double price){
	//			List<Book> books = bookRepository.findByPriceGreaterThan(price);
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("The Books That cost greater than "+price+" Retrieved successfully.");
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("There is no book which costs more than "+price);
	//			}
	//		}

	//Fetch the book by price less than a value
	//		@GetMapping("/book/lessprice/{price}")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookPriceLessThan(@PathVariable double price){
	//			List<Book> books = bookRepository.findByPriceLessThan(price);
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//			
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("The Books That cost less than "+price+" Retrieved successfully.");
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("There is no book which costs less than "+price);
	//			}
	//		}

	//Fetch the book by price Between a range
	//		@GetMapping("/book/pricerange/{startRange}/{endRange}")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookPriceBetween(@PathVariable double startRange,@PathVariable double endRange){
	//			List<Book> books = bookRepository.findByPriceBetween(startRange,endRange);
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//			
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("The Books That costs between "+startRange +" & "+endRange+" Retrieved Successfully. ");
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("There is no book which costs between "+startRange+" & "+endRange);
	//			}
	//		}


	//.....................................................................................................................................

	//Custom Method in Repository Using Query
	// Custom JPQL Queries

	//Fetch book by published year
	//		@GetMapping("/book/year")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookPriceLessThan(){
	//			List<Book> books = bookRepository.getBookByPublishedYear();
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//			
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("The Books Published in the year 2018 retrieved Successfully");
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("There is no book available That publishd in the year 2018 ");
	//			}
	//		}

	//Fetch book by genre
	//		@GetMapping("/book/genre")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenre(@PathVariable String genre){
	//			List<Book> books = bookRepository.getBookByGenre(genre);
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//			
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("The Books of "+ genre +" genre retrieved successfully." );
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("There is no book available in this "+genre);
	//			}
	//		}


	//fetch book by availability
	//		@GetMapping("/book/genre")
	//		public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvailability(@PathVariable boolean availability){
	//			List<Book> books = bookRepository.getBookByAvailability(availability);
	//			ResponseStructure<List<Book>> response =new ResponseStructure<>();
	//			
	//			if(!books.isEmpty()) {
	//				response.setStatusCode(HttpStatus.OK.value());
	//				response.setMessage("Books with availability = " + availability + " retrieved successfully.");
	//				response.setData(books);
	//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	//			}else {
	//				throw new NoRecordAvailableException("No books found with availability = " + availability);
	//			}
	//		}
}
