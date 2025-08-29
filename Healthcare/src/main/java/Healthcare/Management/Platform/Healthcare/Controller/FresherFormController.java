package Healthcare.Management.Platform.Healthcare.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Healthcare.Management.Platform.Healthcare.Model.FresherFormModel;
import Healthcare.Management.Platform.Healthcare.Service.FresherFormService;

@RestController
@RequestMapping("/api/job")
@CrossOrigin(origins = "*")
public class FresherFormController {
	
	@Autowired 
	private FresherFormService fservice;
	
	@PostMapping(value = "/fresher", consumes = "application/json")
	public FresherFormModel saveFresherform(@RequestBody FresherFormModel freshermodel) {
	    return fservice.saveFresher(freshermodel);
	}

}
