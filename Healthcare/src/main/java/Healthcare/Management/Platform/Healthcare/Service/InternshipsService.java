package Healthcare.Management.Platform.Healthcare.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.InternshipsModel;
import Healthcare.Management.Platform.Healthcare.Repo.InternshipsRepo;

@Service
public class InternshipsService {
	
	
	@Autowired
	private InternshipsRepo irepo;
	
	public InternshipsModel saveIntership(InternshipsModel isave)
	{
		return irepo.save(isave);
	}

}
