package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

//Custom Method in Repository Using Naming Convention 
	
	//Fetch the book by author 
	List<Book> findByAuthor(String author);
	
	//Fetch the book by author and genre
	List<Book> findByAuthorAndGenre(String author,String genre);
	
	//Fetch the book by price greater than a value
	List<Book> findByPriceGreaterThan(Double price);
	
	//Fetch the book by price less than a value
	List<Book> findByPriceLessThan(Double price);

	//Fetch the book by price Between a range
	List<Book> findByPriceBetween(double startRange, double endRange);

//.......................................................................................................................
	
//Custom Method in Repository Using Query
// Custom JPQL Queries

	//Fetch book by published year
	@Query("SELECT b FROM Book b WHERE b.publishedYear = 2018")
	List<Book> getBookByPublishedYear();
	
	//Fetch book by genre
	@Query("SELECT b FROM Book b WHERE b.genre = :genre")
	List<Book> getBookByGenre(@org.springframework.data.repository.query.Param("genre") String genre);

	//fetch book by availability
	@Query("SELECT b FROM Book b WHERE b.availability = ?1")
	List<Book> getBookByAvailability(Boolean availability);


	
}
