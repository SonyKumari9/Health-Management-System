package Healthcare.Management.Platform.Healthcare.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Healthcare.Management.Platform.Healthcare.Model.Patient;
import Healthcare.Management.Platform.Healthcare.Service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*") 
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @GetMapping
    public List<Patient> getPatients() {
        return service.getAll();
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.save(patient);
    }

    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        service.delete(id);
        return "Patient deleted successfully!";
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        Patient updated = service.updatePatient(id, patient);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
}
