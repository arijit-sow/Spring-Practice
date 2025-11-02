package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class FoodAppController {

    @GetMapping("/order")
    public String loginForm() {
        return "order.jsp";   // returns JSP page
    }

    @PostMapping("/foodSummary")
    public ModelAndView login() {    	
    	
        ModelAndView view = new ModelAndView("EmployeeLeaveForm.jsp");    
        view.addObject();
        return view;
    }

}
