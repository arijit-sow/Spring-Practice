////Implementing class of Shape
//This is a Spring Bean (because of @Component).
package core_context_dependency;
import org.springframework.stereotype.Component;

//First implementation class
@Component
public class Triangle implements Shape {

	@Override
	public void side() {
		System.out.println("Triangle has 3-sides");
	}
}
