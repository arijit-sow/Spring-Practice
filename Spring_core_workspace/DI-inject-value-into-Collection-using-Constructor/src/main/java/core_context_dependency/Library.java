//DI: inject Value into Collection using constructor
//POJO class
//Library.java
package core_context_dependency;
import java.util.List;
public class Library {
	String name;
	String location;
	List<String> books;
	public Library(String name, String location, List<String> books) {
		
		this.name = name;
		this.location = location;
		this.books = books;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public List<String> getBooks() {
		return books;
	}
	public void setBooks(List<String> books) {
		this.books = books;
	}
	@Override
	public String toString() {
		return "Libraby [name=" + name + ", location=" + location + ", books=" + books + "]";
	}
}
