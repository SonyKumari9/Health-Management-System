package Healthcare.Management.Platform.Healthcare.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.PatientRegistration;
import Healthcare.Management.Platform.Healthcare.Repo.PatientRegistrationRepository;

@Service
public class PatientRegistrationService {
	
	@Autowired 
	private PatientRegistrationRepository pregistration;
	
	public PatientRegistration saveRegistration(PatientRegistration savere)
	{
		return pregistration.save(savere);
	}

	public List<PatientRegistration> getAll() {
		
		return pregistration.findAll();
	}

}
