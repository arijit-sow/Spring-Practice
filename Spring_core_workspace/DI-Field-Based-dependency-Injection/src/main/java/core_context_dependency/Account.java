package core_context_dependency;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Account {
	@Value(value="2345678")
	long accNumber;
	@Value("Arijit")
	String accHolder;
	@Value("4500000")
	double balance;
	
	public void display() {
		System.out.println(accNumber);
		System.out.println(accHolder);
		System.out.println(balance);
	}
}
