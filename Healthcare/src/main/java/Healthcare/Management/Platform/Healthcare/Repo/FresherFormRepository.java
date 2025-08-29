package Healthcare.Management.Platform.Healthcare.Repo;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Healthcare.Management.Platform.Healthcare.Model.FresherFormModel;

@Repository
public interface FresherFormRepository extends JpaRepository<FresherFormModel, Long> {
}
