package Healthcare.Management.Platform.Healthcare.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import Healthcare.Management.Platform.Healthcare.Model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
