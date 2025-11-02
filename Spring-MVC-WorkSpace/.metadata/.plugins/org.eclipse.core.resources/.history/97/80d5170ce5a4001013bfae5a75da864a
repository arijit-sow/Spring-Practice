package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class EmployeeController {

    @GetMapping("/login")
    public String loginForm() {
        return "login.jsp";   // returns JSP page
    }

    @PostMapping("/login")
    public ModelAndView login(HttpServletRequest request) {    	
    	String employeeId = request.getParameter("EmployeeId");
        String password = request.getParameter("password");
        ModelAndView view;
        
        if(employeeId.equals("101") && password.equals("12345")) {
        	view = new ModelAndView("EmployeeLeaveForm.jsp");    
        	return view;
        }else {
            view = new ModelAndView("login.jsp");
        }
        return view;
    }

    @PostMapping("/submit")
    public ModelAndView saveStudent(@ModelAttribute Employee employee) {  
        ModelAndView mav = new ModelAndView("Employee-leave-request.jsp");
        mav.addObject("employee", employee); 
        return mav;
    }
}
