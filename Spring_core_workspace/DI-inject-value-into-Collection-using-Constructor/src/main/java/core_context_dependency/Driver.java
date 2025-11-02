//DI: inject Value into Collection using constructor
//Driver class
//Driver.java
package core_context_dependency;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bnf = new ClassPathXmlApplicationContext("myConfig.xml");
		Library lib = bnf.getBean("myLibrary",Library.class);
//		System.out.println(lib);
		System.out.println("Name of the libraby is: "+lib.name);
		System.out.println("Location od the libraby is: "+lib.location);
		System.out.println("Books in the Library are: "+lib.books);
	}
}
