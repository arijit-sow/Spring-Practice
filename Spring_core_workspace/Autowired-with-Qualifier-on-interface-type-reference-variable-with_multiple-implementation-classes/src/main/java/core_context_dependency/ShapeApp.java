//This is a Spring Bean (because of @Component).
//It uses Dependency Injection with @Autowired and @Qualifier.
package core_context_dependency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class ShapeApp {
	@Autowired
	@Qualifier(value="square") //in value the class name is passes
	Shape shape;
	public void display() {

		System.out.println("display");
		shape.side();
	}
}
