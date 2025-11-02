//Annotation for predefined Classes
//Driver Class --> Driver.java
package core_context_dependency;
import java.util.Scanner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Driver {
	public static void main(String[] args) {
		ApplicationContext app=new AnnotationConfigApplicationContext(MyConfig.class);
		
		Scanner sc=app.getBean("scanner",Scanner.class);
		System.out.println(sc);
	}
}
