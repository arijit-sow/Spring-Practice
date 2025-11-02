// DI: Inject object into reference variable using setter
//Driver Class
//Driver.java
package core_context_dependency;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {

		BeanFactory bnf =new ClassPathXmlApplicationContext("myConfig.xml");
		Student sc=(Student) bnf.getBean("myStudent");
		System.out.println(sc);

	}
}
