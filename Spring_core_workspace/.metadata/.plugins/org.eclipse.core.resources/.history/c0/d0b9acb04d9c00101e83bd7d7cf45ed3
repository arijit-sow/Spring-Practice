package core_context_dependency;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bnf = new AnnotationConfigApplicationContext(myConfig.class);
		Employee em= bnf.getBean("employee",Employee.class);
		Person pr = bnf.getBean("person",Person.class);
		System.out.println(em);
		System.out.println(pr);
	}
}
