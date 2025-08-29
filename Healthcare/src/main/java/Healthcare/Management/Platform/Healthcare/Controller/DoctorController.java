package Healthcare.Management.Platform.Healthcare.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Healthcare.Management.Platform.Healthcare.Model.Doctor;
import Healthcare.Management.Platform.Healthcare.Service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*") 
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping 
    public List<Doctor> getAll() {
    	return service.getAll();
    	}
    
    @GetMapping("/{id}") public Doctor getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public Doctor create(@RequestBody Doctor doctor) { return service.save(doctor); }
    @PutMapping("/{id}") public Doctor update(@PathVariable Long id, @RequestBody Doctor doctor) { doctor.setId(id); return service.save(doctor); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
