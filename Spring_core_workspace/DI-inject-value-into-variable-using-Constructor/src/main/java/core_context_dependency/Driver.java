// DI: inject value into variable using constructor.
//Driver Class
//Driver.java
package core_context_dependency;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bnf = new ClassPathXmlApplicationContext("myConfig.xml");
		Employee em= bnf.getBean("myEmployee",Employee.class);
		//System.out.println(em);
		System.out.println("Employee Name :"+ em.getName());
		System.out.println("Employee Id :"+ em.getId());
		System.out.println("Employee Salary :"+em.getSalary());
	}
}
