//Driver.java
//Driver Class or Main Class

package jsp.springcore;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		BeanFactory factory	= new ClassPathXmlApplicationContext("mineConfig.xml");
		//person p = (person)facctory.getBean("myPerson");
		Person p = factory.getBean("myPerson",Person.class);
		System.out.println(p);
	}

}
