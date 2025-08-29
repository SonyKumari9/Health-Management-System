package Healthcare.Management.Platform.Healthcare.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.SurgeryModel;
import Healthcare.Management.Platform.Healthcare.Repo.SurgeryRepo;

@Service
public class SurgeryService {
	
	@Autowired

	private SurgeryRepo srepo;
	
	public SurgeryModel saveSurgery(SurgeryModel surgery)
	{
		return srepo.save(surgery);
	}
}
