package Healthcare.Management.Platform.Healthcare.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import Healthcare.Management.Platform.Healthcare.Model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}

