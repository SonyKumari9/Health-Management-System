package Healthcare.Management.Platform.Healthcare.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.ContactModel;
import Healthcare.Management.Platform.Healthcare.Repo.ContactRepo;

@Service
public class ContactService {
	
	@Autowired 
	private ContactRepo contactrepo;
	
	public ContactModel saveContact(ContactModel c)
	{
		return contactrepo.save(c);
	}
	
	

}
