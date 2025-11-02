//Using @Autowired on interface type ref-variable
//Implementation class of Interface Mobile
//@Autowired will search for this class
//Realme.java
package core_context_dependency;
import org.springframework.stereotype.Component;

@Component
public class Realme implements Mobile {

	@Override
	public void ring() {
		System.out.println("Mobile is ringing");
	}
}
