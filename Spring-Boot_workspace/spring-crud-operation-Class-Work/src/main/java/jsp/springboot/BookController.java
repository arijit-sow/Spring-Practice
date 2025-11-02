package jsp.springboot;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class BookController {
	@Autowired
	private BookRepository bookRepository;

	//	//Insert a record
	//	@PostMapping("/book")
	//	public String saveBook(@RequestBody Book book) {
	//		bookRepository.save(book);
	//		return "Book Record Saved";
	//	}

	//Insert a record using User defined class ResponseStructure
	//	@PostMapping("/book")
	//	public ResponseStructure<Book> saveBook(@RequestBody Book book) {
	//		ResponseStructure<Book> response = new ResponseStructure<Book>();
	//		response.setStatusCode(HttpStatus.CREATED.value());
	//		response.setMessage("Book Record Saved");
	//		response.setData(bookRepository.save(book));
	//
	//		return response;
	//	}

	//Insert a record using a User defined class ResponseStructure & a pre-defined class ResponseEntity 
	@PostMapping("/book")
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Record Saved");
		response.setData(bookRepository.save(book));

		return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.CREATED);
	}

	//.........................................................................................................




	//Save All Book
	//	@PostMapping("/bookAll")
	//	public String saveAllBook(@RequestBody List<Book> books) {
	//		bookRepository.saveAll(books);
	//		return "Book Record Saved";
	//	}

	//Save All Book using User defined class ResponseStructure 
//	@PostMapping("/bookAll")
//	public ResponseStructure<List<Book>> saveAllBook(@RequestBody List<Book> books) {
//
//		ResponseStructure<List<Book>> response = new ResponseStructure<>();
//
//		response.setStatusCode(HttpStatus.CREATED.value());
//		response.setMessage("Book Records Saved");
//		response.setData(bookRepository.saveAll(books));
//
//		return response;
//	}
	
	//Save All Book using User defined class ResponseStructure & a pre-defined class ResponseEntity 
	@PostMapping("/bookAll")
	public  ResponseEntity<ResponseStructure<List<Book>>> saveAllBook(@RequestBody List<Book> books) {
		
		ResponseStructure<List<Book>> response = new ResponseStructure<>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Records Saved");
		response.setData(bookRepository.saveAll(books));
		
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
	}


	//..........................................................................................................

//		fetch all records
//		@GetMapping("/book")
//		public List<Book> getAllBooks(){
//			return bookRepository.findAll();
//		}

	//fetch all records using User defined class ResponseStructure
//	@GetMapping("/book")
//	public ResponseStructure<List<Book>> getAllBooks(){
//		List<Book> books= bookRepository.findAll();
//		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
//
//		if(!books.isEmpty()) {
//			response.setStatusCode(HttpStatus.OK.value());
//			response.setMessage("Book records saved");
//			response.setData(books);
//			return response;
//		}
//		else {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("Book records not Found");
//			return response;
//		}
//	}
	
	//fetch all records using User defined class ResponseStructure & a pre-defined class ResponseEntity 
//		@GetMapping("/book")
//		public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks(){
//			List<Book> books= bookRepository.findAll();
//			ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
//
//			if(!books.isEmpty()) {
//				response.setStatusCode(HttpStatus.OK.value());
//				response.setMessage("Book records saved");
//				response.setData(books);
//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
//			}
//			else {
//				response.setStatusCode(HttpStatus.NOT_FOUND.value());
//				response.setMessage("Book records not Found");
//				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.NOT_FOUND);
//			}
//		}
	
	
		@GetMapping("/book")
		public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks(){
			List<Book> books= bookRepository.findAll();
			ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
			
			if(!books.isEmpty()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Book records saved");
				response.setData(books);
				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
			}
			else 
				throw new NoRecordAvailab
		}

	//.....................................................................................................

	//Fetching the data by Id
	//	@GetMapping("/book/{id}")
	//	public Book getBookById(@PathVariable Integer id) {
	//		Optional<Book> opt = bookRepository.findById(id);
	//
	//		if(opt.isPresent()) {
	//			System.out.println("Data Found...\nFething The Data...");
	//			return opt.get();
	//		}
	//		else {
	//			return null;
	//		}
	//	}

	//Fetching the data by Id using User defined class ResponseStructure
//	@GetMapping("/book/{id}")
//	public ResponseStructure<Book> getBookById(@PathVariable Integer id) {
//		Optional<Book> opt = bookRepository.findById(id);
//		ResponseStructure<Book> response = new ResponseStructure<Book>();
//
//		if(opt.isPresent()) {
//			response.setStatusCode(HttpStatus.OK.value());
//			response.setMessage("Book record retrieved" );
//			response.setData(opt.get());
//			return response;
//		}else {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("Book not found for ID: " + id+" does not exist");
//			return response;
//		}
//	}
	
	
	//Fetching the data by Id using User defined class ResponseStructure & a pre-defined class ResponseEntity 
	@GetMapping("/book/{id}")
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {
		Optional<Book> opt = bookRepository.findById(id);
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Book record retrieved" );
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Book not found for ID: " + id+" does not exist");
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.NOT_FOUND);
		}
	}

	//.....................................................................................................

	//Update a Record
	//	@PutMapping("/book")
	//	public String updateBook(@RequestBody Book book) {
	//
	//		if(book.getId() ==null) // checks first if id is null or not
	//			return "ID Must be Passed";
	//
	//		if(book.getId()!=null) {
	//			Optional<Book> opt = bookRepository.findById(book.getId());
	//
	//			if(opt.isPresent()) {
	//				bookRepository.save(book);
	//			}
	//			return "Book Record Updtaed";
	//		}
	//		return "Id Not Available";
	//	}


	//Update a Record using User defined class ResponseStructure
//	@PutMapping("/book")
//	public ResponseStructure<Book> updateBook(@RequestBody Book book) {
//		ResponseStructure<Book> response = new ResponseStructure<Book>();
//
//		if(book.getId() ==null) {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("id must be passed");
//			return response;
//		}
//
//		Optional<Book> opt = bookRepository.findById(book.getId());
//		if(opt.isPresent()) {
//			response.setStatusCode(HttpStatus.OK.value());
//			response.setMessage("Book record with id: "+ book.getId() + "Updated successfully");
//			response.setData(bookRepository.save(book));
//			return response;
//		}else {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("Book record with "+book.getId()+" does not exist");
//			return response;
//		}
//	}
	
	
	//Update a Record using User defined class ResponseStructure & a pre-defined class ResponseEntity 
	@PutMapping("/book")
	public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		
		if(book.getId() ==null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("id must be passed");
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.NOT_FOUND);
		}
		
		Optional<Book> opt = bookRepository.findById(book.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Book record with id: "+ book.getId() + "Updated successfully");
			response.setData(bookRepository.save(book));
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Book record with "+book.getId()+" does not exist");
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.NOT_FOUND);
		}
	}

	//.....................................................................................................
	//Delete the record
	//	@DeleteMapping("/book/{id}")
	//	public String deleteBook(@PathVariable Integer id) {
	//		Optional<Book> opt =  bookRepository.findById(id);
	//
	//		if(opt.isPresent()) {
	//			bookRepository.delete(opt.get());
	//			return "Record deleted";
	//		}
	//		return "Id is not present in the database";
	//	}

	//Delete the record using User defined class ResponseStructure
//	@DeleteMapping("/book/{id}")
//	public ResponseStructure<String> deleteBook(@PathVariable Integer id) {
//		Optional<Book> opt =  bookRepository.findById(id);
//
//		ResponseStructure<String> response = new ResponseStructure<String>();
//
//		if(opt.isPresent()) {
//			bookRepository.delete(opt.get());
//			response.setStatusCode(HttpStatus.OK.value());
//			response.setMessage("Book record with id: "+ id + "Deleted successfully");
//			response.setData("Success");
//
//			return response;
//		}else {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("Book record with id: "+ id + "Does not exists");
//			response.setData("faliure");
//
//			return response;
//		}
//	}
	
	//Delete the record using User defined class ResponseStructure & a pre-defined class ResponseEntity 
	@DeleteMapping("/book/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
		Optional<Book> opt =  bookRepository.findById(id);
		
		ResponseStructure<String> response = new ResponseStructure<String>();
		
		if(opt.isPresent()) {
			bookRepository.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Book record with id: "+ id + "Deleted successfully");
			response.setData("Success");
			
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Book record with id: "+ id + "Does not exists");
			response.setData("faliure");
			
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
		}
	}

	
	
//............................................................................................................
	
	
	
	
	
	@GetMapping("/books/{author}/{genre}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBooksByAuthorAndGenre(
	        @PathVariable String author,
	        @PathVariable String genre) {
	    
	    List<Book> books = bookRepository.findByAuthorAndGenre(author, genre);
	    ResponseStructure<List<Book>> response = new ResponseStructure<>();

	    if (!books.isEmpty()) {
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Books by author '" + author + "' and genre '" + genre + "' retrieved successfully.");
	        response.setData(books);
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new NoRecordAvailableException("No books found for author: '" + author + "' and genre: '" + genre + "'.");
	    }
	}
	
	
	@GetMapping("/books/availability/{availability}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBooksByAvailability(@PathVariable boolean availability) {
	    List<Book> books = bookRepository.getBookByAvailability(availability);
	    ResponseStructure<List<Book>> response = new ResponseStructure<>();

	    if (!books.isEmpty()) {
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Books with availability = " + availability + " retrieved successfully.");
	        response.setData(books);
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new NoRecordAvailableException("No books found with availability = " + availability);
	    }
	}


}



























