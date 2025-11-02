//DI: Inject value into Map using setter
//DriverClass
//Drievr.java
package core_context_dependency;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Driver {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		BeanFactory factory	= new ClassPathXmlApplicationContext("myConfig.xml");
		//person p = (person)facctory.getBean("myPerson");
		Student s = factory.getBean("myStudent",Student.class);
//		System.out.println(s);
		System.out.println("Record Inserted");
		System.out.println("Id : "+s.getId());
		System.out.println("Name : "+s.getName());
		System.out.println("Marks : "+s.getMarks());
	}
}
