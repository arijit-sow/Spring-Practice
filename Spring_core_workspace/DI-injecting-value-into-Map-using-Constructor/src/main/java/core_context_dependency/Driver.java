//DI: inject Value into Map using constructor
//Driver.java
package core_context_dependency;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Driver {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		BeanFactory factory	= new ClassPathXmlApplicationContext("myConfig.xml");
		Resturent res= factory.getBean("myResturent",Resturent.class);
//		System.out.println(res);
		System.out.println("The Resturent name: "+res.name);
		System.out.println("The Resturent Location: "+res.location);
		System.out.println("The Menue "+res.dishes);
		
	}
}
