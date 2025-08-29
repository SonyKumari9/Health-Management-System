package Healthcare.Management.Platform.Healthcare.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.ExperienceJobModel;
import Healthcare.Management.Platform.Healthcare.Repo.ExperienceJobRepo;

@Service
public class ExperienceJobService {
	
	
	@Autowired 
	private ExperienceJobRepo exrepo;
	
	public ExperienceJobModel saveExperience(ExperienceJobModel e)
	{
		return exrepo.save(e);
	}

}
