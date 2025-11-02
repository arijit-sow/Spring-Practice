//This is a Spring Bean (because of @Component).

package core_context_dependency;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// Third implementation marked as Primary
@Component
@Primary
public class Circle implements Shape {
    @Override
    public void side() {
        System.out.println("Circle has infinite sides");
    }
}
