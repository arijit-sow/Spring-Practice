//Using @Autowired on interface type ref-variable
//Person.java
package core_context_dependency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {
	@Autowired //it will search for the implementation class for mobile interface.
	Mobile mobile;
	
	public void use() {
		System.out.println("Person is using mobile");
		mobile.ring();
	}
}
