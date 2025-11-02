package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

//import jakarta.servlet.http.HttpServletRequest;

@Controller
public class FormController {
	@GetMapping("/form")
	public String triggerForm() {
		return "studentForm.jsp";
	}
//	@PostMapping("/save")
//	public ModelAndView saveStudent(HttpServletRequest request) {
//		String name = request.getParameter("studentName");
//		String id = request.getParameter("studentId");
//		String age = request.getParameter("studentAge");
//		String gender = request.getParameter("studentGender");
//		
//		ModelAndView view = new ModelAndView("display.jsp");
//		view.addObject("sName",name);
//		view.addObject("sId",id);
//		view.addObject("sAge",age);
//		view.addObject("sGender",gender);
//		return view;
//	}
	
	
	
	@PostMapping("/save")
	public ModelAndView saveStudent(@ModelAttribute Student student) {
		
		ModelAndView view = new ModelAndView("display-with-model-annotation.jsp");
		return view;
	}
}
