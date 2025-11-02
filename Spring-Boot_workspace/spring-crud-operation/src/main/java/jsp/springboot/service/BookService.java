package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.dao.BookDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.exception.IdNotFoundException;

@Service
public class BookService {

	@Autowired
	private BookDao bookDao;

	// save single record
	public ResponseEntity<ResponseStructure<Book>> saveBook(Book book) {
		ResponseStructure<Book> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book record saved");
		response.setData(bookDao.saveBook(book));

		return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.CREATED);
	}

	// Save multiple records
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBook(List<Book> books) {
		ResponseStructure<List<Book>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("All book records saved");
		response.setData(bookDao.saveAllBook(books));

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	// Fetch all records
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
		List<Book> books = bookDao.getAllBooks();
		ResponseStructure<List<Book>> response = new ResponseStructure<>();

		if (!books.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All book records retrieved");
			response.setData(books);
			return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("No book records found");
		}
	}

	// Fetch by ID
	public ResponseEntity<ResponseStructure<Book>> getBookById(Integer id) {
		Optional<Book> opt = bookDao.getBookById(id);
		ResponseStructure<Book> response = new ResponseStructure<>();

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Book record retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("Book with ID " + id + " not found");
		}
	}


	//Update a Record
	public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book){

		ResponseStructure<Book> response = new ResponseStructure<Book>();
		if(book.getId() ==null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("id must be passed");
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.NOT_FOUND);
		}

		Optional<Book> opt = bookDao.getBookById(book.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Book record with id: "+ book.getId() + "Updated successfully");
			response.setData(bookDao.saveBook(book));
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
		}else 

			throw new NoRecordAvailableException("Book Record Not Available");
	}
	
	
	//Delete a Record
	public ResponseEntity<ResponseStructure<String>> deleteBook(Integer id) {
	    Optional<Book> opt = bookDao.getBookById(id);
	    ResponseStructure<String> response = new ResponseStructure<>();

	    if (opt.isPresent()) {
	        bookDao.deleteBook(opt.get());
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Book record with id: " + id + " deleted successfully");
	        response.setData("Success");

	        return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
	    } else {
	        throw new IdNotFoundException("Id: " + id + " does not exist");
	    }
	}
	
	
//--------------------------------------------------------------------------------------------------------------------
//Custom Method in Repository Using Naming Convention
	
	//Fetch the book by author 
	@GetMapping("/book/author/{author}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author){
		List<Book> books = bookDao.getBookByAuthor(author);
		ResponseStructure<List<Book>> response =new ResponseStructure<>();

		if(!books.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Book records with author : " +author+" Retrieved..");
			response.setData(books);
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
		}else {
			throw new NoRecordAvailableException("Book records with author : " +author+" does not exist..");
		}
	}

}
