package Healthcare.Management.Platform.Healthcare.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Healthcare.Management.Platform.Healthcare.Model.ExperienceJobModel;
import Healthcare.Management.Platform.Healthcare.Service.ExperienceJobService;

@RestController
@RequestMapping("api/job")
@CrossOrigin(origins="*")
public class ExperienceJobController {
	
	@Autowired
	private ExperienceJobService eservice;
	
	
	@PostMapping("/experience")
	public ExperienceJobModel saveExperienceForm(@RequestBody ExperienceJobModel emodel)
	{
		return eservice.saveExperience(emodel);
	}

}
