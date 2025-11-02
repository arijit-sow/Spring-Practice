//DI: Inject value into Collection using setter
//Main class or Driver class
//Driver.java
package core_context_dependency;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bn= new ClassPathXmlApplicationContext("myConfig.xml");
		Student s=bn.getBean("myStudent",Student.class);
//		System.out.println(s);
		System.out.println("Student Id : "+s.getId());
		System.out.println("Student Name : "+s.getName());
		System.out.println("Enrolled Courses : "+s.getCourses());
	}
}
