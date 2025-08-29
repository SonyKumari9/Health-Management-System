package Healthcare.Management.Platform.Healthcare.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Healthcare.Management.Platform.Healthcare.Model.PatientRegistration;
import Healthcare.Management.Platform.Healthcare.Service.PatientRegistrationService;

@RestController
@RequestMapping("/api/register")
@CrossOrigin(origins ="*")
public class PatientRegistrationController {
	
	@Autowired
	private PatientRegistrationService prservice;
	
	@PostMapping
	public PatientRegistration saveRegistration(@RequestBody PatientRegistration pr)
	{
		return prservice.saveRegistration(pr);
	}
	
	@GetMapping
	public List<PatientRegistration> getAllRegistrations()
	{
		return prservice.getAll();
	}

}
