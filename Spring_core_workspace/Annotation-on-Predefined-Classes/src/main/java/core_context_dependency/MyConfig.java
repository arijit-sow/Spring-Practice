//Annotation for predefined Classes
//Configuration class --> MyConfig.java
package core_context_dependency;
import java.util.Scanner; 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "core_context_dependency")
public class MyConfig {
	@Bean("scanner")
	public Scanner getScanner() {
		return new Scanner(System.in);
	}
}
