package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.entity.Book;
import jsp.springboot.repository.BookRepository;

@Repository
public class BookDao {

    @Autowired
    private BookRepository bookRepository;

    // insert a record
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // insert multiple records
    public List<Book> saveAllBook(List<Book> books) {
        return bookRepository.saveAll(books);
    }

    // fetch all the records
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // fetch by id — return Optional
    public Optional<Book> getBookById(Integer id) {
        return bookRepository.findById(id);
    }
    
    //Delete by id
    public void deleteBook(Book book) {
    		bookRepository.delete(book);
    }
    
	//Fetch the book by author 
	public List<Book> getBookByAuthor(@PathVariable String author){
		return bookRepository.findByAuthor(author);
	}
}
