//This is a Spring Bean (because of @Component).
//It uses Dependency Injection with @Autowired and @Qualifier.
package core_context_dependency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ShapeApp {
	@Autowired
	Shape shape; // No qualifier needed
	public void display() {

		System.out.println("display");
		shape.side();
	}
}
