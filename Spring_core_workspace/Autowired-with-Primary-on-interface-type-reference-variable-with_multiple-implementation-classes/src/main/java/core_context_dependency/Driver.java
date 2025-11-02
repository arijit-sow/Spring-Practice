//Driver Class
package core_context_dependency;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {

		ApplicationContext app=new AnnotationConfigApplicationContext(MyConfig.class);
		ShapeApp sp=app.getBean("shapeApp",ShapeApp.class);
		sp.display();
	}
}
