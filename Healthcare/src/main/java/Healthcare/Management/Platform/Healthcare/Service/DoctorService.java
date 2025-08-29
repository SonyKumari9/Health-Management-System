package Healthcare.Management.Platform.Healthcare.Service;


import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.Doctor;
import Healthcare.Management.Platform.Healthcare.Repo.DoctorRepository;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }

    public List<Doctor> getAll() { return repo.findAll(); }
    public Doctor getById(Long id) { return repo.findById(id).orElse(null); }
    public Doctor save(Doctor doctor) { return repo.save(doctor); }
    public void delete(Long id) { repo.deleteById(id); }
}

