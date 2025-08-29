package Healthcare.Management.Platform.Healthcare.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Healthcare.Management.Platform.Healthcare.Model.InternshipsModel;
import Healthcare.Management.Platform.Healthcare.Service.InternshipsService;

@RestController
@RequestMapping("api/intership")
@CrossOrigin(origins="*")
public class InternshipsController {
	
	
	@Autowired
	private InternshipsService intership;
	
	@PostMapping("/save")
	public InternshipsModel saveIntershipInfo(@RequestBody InternshipsModel model)
	{
		return intership.saveIntership(model);
	}

}
