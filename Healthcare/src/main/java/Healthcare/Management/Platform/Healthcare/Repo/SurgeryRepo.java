package Healthcare.Management.Platform.Healthcare.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Healthcare.Management.Platform.Healthcare.Model.SurgeryModel;

@Repository
public interface SurgeryRepo extends JpaRepository<SurgeryModel, Long> {

}
