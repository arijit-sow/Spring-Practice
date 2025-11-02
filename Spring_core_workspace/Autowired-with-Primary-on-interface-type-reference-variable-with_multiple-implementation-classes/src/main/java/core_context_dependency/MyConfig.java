//Configuration class
//MyConfig.java

package core_context_dependency;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration //It will make the class configuration class.
@ComponentScan(basePackages = "core_context_dependency") //it will configure the package.
public class MyConfig {

}
