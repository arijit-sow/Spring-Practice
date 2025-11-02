package jsp.springboot.spring_boot_demo;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
public class MyController {
	
	@GetMapping("/home")
	public String homePage() {
		return "Hello Welcome to Home Page...";
	}
	
	
	//Passing value using Query String:
	@GetMapping("/employee")
	public String employeeDetails(@RequestParam int id, @RequestParam String name) {
		return "Id : "+id+ "\nname : "+name;
	}
	
	
	//Passing value using Path Variable:
	@GetMapping("/student/{name}/{marks}")
	public String getStudent(@PathVariable String name,@PathVariable double marks)
	{
		return "Name : "+name+"\nMarks : "+marks;
	}
	
	
	//Passing value using Header Parameter:
	@GetMapping("/application")
	public String application(@RequestHeader double appVersion, @RequestHeader String appName) 
	{
		return "App Name : "+appName+"\nApp Version : "+appVersion;
	}
	
	@PostMapping("/employee")
	public String saveEmployee(@RequestBody Employee employee) {
		return employee.toString();
	}
	
}
