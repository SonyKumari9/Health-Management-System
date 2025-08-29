package Healthcare.Management.Platform.Healthcare.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Healthcare.Management.Platform.Healthcare.Model.LoginModel;
import Healthcare.Management.Platform.Healthcare.Repo.AuthRepo;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthRepo loginrepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> user) {
        System.out.println("Incoming request: " + user);

        String mobno = user.get("mobno");
        String password = user.get("password");

        LoginModel dbUser = loginrepo.findByMobnoAndPassword(mobno, password);

        if (dbUser != null) {
            String role = (dbUser.getDr_name() != null) ? "DOCTOR" : "PATIENT";

            return ResponseEntity.ok(Map.of(
                "id", dbUser.getId(),
                "drname", dbUser.getDr_name(),
                "patientname", dbUser.getPatient_name(),
                "role", role
            ));
        } else {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }
    }
}
