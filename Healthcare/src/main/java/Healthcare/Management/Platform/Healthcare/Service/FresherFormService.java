package Healthcare.Management.Platform.Healthcare.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Healthcare.Management.Platform.Healthcare.Model.FresherFormModel;
import Healthcare.Management.Platform.Healthcare.Repo.FresherFormRepository;


@Service
public class FresherFormService {

    @Autowired
    private FresherFormRepository frepo;

    public FresherFormModel saveFresher(FresherFormModel fresher) {
        return frepo.save(fresher);  
    }
}
