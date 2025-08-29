package Healthcare.Management.Platform.Healthcare.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Healthcare.Management.Platform.Healthcare.Model.PatientRegistration;

@Repository
public interface PatientRegistrationRepository extends JpaRepository<PatientRegistration, Long> {

	
}
