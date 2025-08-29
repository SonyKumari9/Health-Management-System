package Healthcare.Management.Platform.Healthcare.Service;




import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.Appointment;
import Healthcare.Management.Platform.Healthcare.Repo.AppointmentRepository;

import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository repo;

    public AppointmentService(AppointmentRepository repo) {
        this.repo = repo;
    }

    public List<Appointment> getAll() { return repo.findAll(); }
    public Appointment getById(Long id) { return repo.findById(id).orElse(null); }
    public Appointment save(Appointment appt) { return repo.save(appt); }
    public void delete(Long id) { repo.deleteById(id); }
}
