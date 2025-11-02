//DI: inject object into reference-variable using constructor.
//Driver class
//Driver.java
package core_context_dependency;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bnf = new ClassPathXmlApplicationContext("myConfig.xml");
		Passenger ps= bnf.getBean("myPassenger",Passenger.class);
		ps.travel();
	}
}
