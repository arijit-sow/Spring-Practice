package jsp.springboot;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CompanyController {

	@Autowired
	private CompanyRepository companyRepository;

	
	//insert a record
	@PostMapping("/company")
	public ResponseEntity<ResponseStructure<Company>> saveCompnay(@RequestBody Company company){
		ResponseStructure<Company> response = new ResponseStructure<Company>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Company Record Saved");
		response.setData(companyRepository.save(company));

		return new ResponseEntity<ResponseStructure<Company>>(response,HttpStatus.CREATED);
	}

	//Insert Multiple Record
	@PostMapping("/companyAll")
	public  ResponseEntity<ResponseStructure<List<Company>>> saveAllBook(@RequestBody List<Company> company) {

		ResponseStructure<List<Company>> response = new ResponseStructure<>();

		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Records Saved");
		response.setData(companyRepository.saveAll(company));

		return new ResponseEntity<ResponseStructure<List<Company>>>(response,HttpStatus.CREATED);
	}

	//Get All Records
	@GetMapping("/company")
	public ResponseEntity<ResponseStructure<List<Company>>> getAllCompany(){
		List<Company> company= companyRepository.findAll();
		ResponseStructure<List<Company>> response = new ResponseStructure<List<Company>>();

		if(!company.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("company records saved");
			response.setData(company);
			return new ResponseEntity<ResponseStructure<List<Company>>>(response,HttpStatus.OK);
		}
		else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Company records not Found");
			return new ResponseEntity<ResponseStructure<List<Company>>>(response,HttpStatus.NOT_FOUND);
		}
	}

	//Fetching the data by Id
	@GetMapping("/company/{id}")
	public ResponseEntity<ResponseStructure<Company>> getCompanyById(@PathVariable Integer id) {
		Optional<Company> opt = companyRepository.findById(id);
		ResponseStructure<Company> response = new ResponseStructure<Company>();

		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Company record retrieved" );
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Company>>(response,HttpStatus.OK);
		}else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("COmpany not found for ID: " + id+" does not exist");
			return new ResponseEntity<ResponseStructure<Company>>(response,HttpStatus.NOT_FOUND);
		}
	}

	//Update a Record
	@PutMapping("/company")
	public  ResponseEntity<ResponseStructure<Company>> updateCompany(@RequestBody Company company){
		ResponseStructure<Company> response = new ResponseStructure<Company>();
		if(company.getId() == null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("id must be passed");
			return new ResponseEntity<ResponseStructure<Company>>(response,HttpStatus.NOT_FOUND);	
		}
		Optional<Company> opt = companyRepository.findById(company.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Company record with id: "+ company.getId() + "Updated successfully");
			response.setData(companyRepository.save(company));
			return new ResponseEntity<ResponseStructure<Company>>(response,HttpStatus.OK);
		}
		else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Company record with "+company.getId()+" does not exist");
			return new ResponseEntity<ResponseStructure<Company>>(response,HttpStatus.NOT_FOUND);
		}
	}
	
	//Delete the record 
		@DeleteMapping("/company/{id}")
		public ResponseEntity<ResponseStructure<String>> deleteCompany(@PathVariable Integer id) {
			Optional<Company> opt =  companyRepository.findById(id);
			
			ResponseStructure<String> response = new ResponseStructure<String>();
			
			if(opt.isPresent()) {
				companyRepository.delete(opt.get());
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Company record with id: "+ id + " Deleted successfully");
				response.setData("Success");
				
				return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
			}else {
				response.setStatusCode(HttpStatus.NOT_FOUND.value());
				response.setMessage("Company record with id: "+ id + "Does not exists");
				response.setData("faliure");
				
				return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
			}
		}

}
