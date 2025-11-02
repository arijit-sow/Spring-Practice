package core_context_dependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Bank {
	@Autowired
	Account account;
	
	public void netBanking() {
		System.out.println("Net banking Enebled");
		account.display();
	}
}
