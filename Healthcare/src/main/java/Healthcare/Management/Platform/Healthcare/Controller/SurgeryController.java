package Healthcare.Management.Platform.Healthcare.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Healthcare.Management.Platform.Healthcare.Model.SurgeryModel;
import Healthcare.Management.Platform.Healthcare.Service.SurgeryService;

@RestController
@RequestMapping("api/surgery")
@CrossOrigin(origins="*")
public class SurgeryController {
	
	@Autowired
	private SurgeryService servicesurgery;
	
	
	@PostMapping("save")
	public SurgeryModel saveSurgeryInfo(@RequestBody SurgeryModel smodel)
	{
		return servicesurgery.saveSurgery(smodel);
	}

}
