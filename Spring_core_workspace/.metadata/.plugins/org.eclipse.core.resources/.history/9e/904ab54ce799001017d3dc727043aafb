package core_context_dependency;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context =new AnnotationConfigApplicationContext(MyConfig.class);
		Bank bank =context.getBean("bank",Bank.class);
		bank.netBanking();
	}
}
