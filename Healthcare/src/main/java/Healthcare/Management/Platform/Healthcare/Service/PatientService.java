package Healthcare.Management.Platform.Healthcare.Service;



import org.springframework.stereotype.Service;

import Healthcare.Management.Platform.Healthcare.Model.Patient;
import Healthcare.Management.Platform.Healthcare.Repo.PatientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository repo;

    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    public List<Patient> getAll() {
        return repo.findAll();
    }

    public Patient save(Patient patient) {
        return repo.save(patient);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
    public Patient updatePatient(Long id, Patient updatedPatient) {
        Optional<Patient> existing = repo.findById(id);
        if (existing.isPresent()) {
            Patient patient = existing.get();
            patient.setName(updatedPatient.getName());
            patient.setAge(updatedPatient.getAge());
            patient.setGender(updatedPatient.getGender());
            patient.setDisease(updatedPatient.getDisease());
            patient.setContact(updatedPatient.getContact());
            return repo.save(patient);
        }
        return null;
    }
}

