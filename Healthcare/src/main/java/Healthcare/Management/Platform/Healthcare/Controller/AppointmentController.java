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

import Healthcare.Management.Platform.Healthcare.Model.Appointment;
import Healthcare.Management.Platform.Healthcare.Service.AppointmentService;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping public List<Appointment> getAll() { return service.getAll(); }
    
    @GetMapping("/{id}") public Appointment getById(@PathVariable Long id) { return service.getById(id); }
    
    @PostMapping public Appointment create(@RequestBody Appointment appt) { return service.save(appt); }
    
    @PutMapping("/{id}") public Appointment update(@PathVariable Long id, @RequestBody Appointment appt) { appt.setId(id); return service.save(appt); }
    
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}


