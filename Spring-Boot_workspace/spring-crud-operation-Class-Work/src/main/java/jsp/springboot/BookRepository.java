package jsp.springboot;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Integer> {

    // Fetch the book by author 
    List<Book> findByAuthor(String author);
    
    // Fetch the book by author and genre
    List<Book> findByAuthorAndGenre(String author, String genre);
    
    // Fetch the book by price greater than a value
    List<Book> findByPriceGreaterThan(Double price);
    
    // Fetch the book by price less than a value
    List<Book> findByPriceLessThan(Double price);

    // Fetch the book by price between a range
    List<Book> findByPriceBetween(double startRange, double endRange);

    // -----------------------------------------------------------------------------------
    // Custom JPQL Queries

    // Fetch books published in 2018
    @Query("SELECT b FROM Book b WHERE b.publishedYear = 2018")
    List<Book> getBookByPublishedYear();

    // Fetch books by genre
    @Query("SELECT b FROM Book b WHERE b.genre = :genre")
    List<Book> getBookByGenre(@Param("genre") String genre);

    // Fetch books by availability
    @Query("SELECT b FROM Book b WHERE b.availability = ?1")
    List<Book> getBookByAvailability(Boolean availability);
}

