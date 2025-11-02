//Implementing class of Shape
//This is a Spring Bean (because of @Component).
package core_context_dependency;
import org.springframework.stereotype.Component;

//Second implementation class
@Component
public class Square implements Shape {
	@Override
	public void side() {
		System.out.println("Suare has 4-sides");
	}
}
