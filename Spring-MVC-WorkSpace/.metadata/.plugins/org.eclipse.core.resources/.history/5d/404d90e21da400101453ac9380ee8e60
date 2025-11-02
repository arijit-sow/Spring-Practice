package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {
	@GetMapping("/home")
	public String homePage() {
		return "home.jsp";
	}
	@GetMapping("/user")
	public String userPage() {
		return "user.jsp";
	}
	@GetMapping("/student")
	public String getStudentInfo(Model model) {
		model.addAttribute("sId","101");
		model.addAttribute("sName","Arijit");
		model.addAttribute("sAge","25");
		return "student.jsp";
	}
	@GetMapping("/employee")
	public String getEmployee(ModelMap modelMap) {
		modelMap.put("eName","Arijit");
		modelMap.put("eSal","101000");
		modelMap.put("eAge","25");
		return "employee.jsp";
	}
	
	@GetMapping("/application")
	public ModelAndView getAppInfo() {
		ModelAndView view = new ModelAndView("app.jsp");
		view.addObject("appName","Whatsapp");
		view.addObject("appVersion","45.4");
		return view;
	}
	
	@GetMapping("/studentForm")
	public String StudentForm() {
		return "studentForm.jsp";
	}

}