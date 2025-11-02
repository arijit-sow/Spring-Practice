//Using @Autowired on interface type ref-variable
//Driver class
//Driver.java
package core_context_dependency;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context =new AnnotationConfigApplicationContext(MyConfig.class);
		Person p=context.getBean("person",Person.class);
		p.use();
	}
}
