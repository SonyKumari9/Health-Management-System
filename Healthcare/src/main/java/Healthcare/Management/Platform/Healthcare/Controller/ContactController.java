package Healthcare.Management.Platform.Healthcare.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Healthcare.Management.Platform.Healthcare.Model.ContactModel;
import Healthcare.Management.Platform.Healthcare.Service.ContactService;

@RestController
@RequestMapping("api/contact")
@CrossOrigin(origins="*")
public class ContactController {
	
	@Autowired
	private ContactService cservice;
	
	@PostMapping()
	public ContactModel saveContact(@RequestBody ContactModel cconmodel)
	{
		return cservice.saveContact(cconmodel);
	}

}
