package Healthcare.Management.Platform.Healthcare.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table(name = "login_db")
public class LoginModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String address;
    private int age;
    private String mobno;
    private String password;

    private String dr_name;
    private String patient_name;

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getMobno() { return mobno; }
    public void setMobno(String mobno) { this.mobno = mobno; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getDr_name() { return dr_name; }
    public void setDr_name(String dr_name) { this.dr_name = dr_name; }

    public String getPatient_name() { return patient_name; }
    public void setPatient_name(String patient_name) { this.patient_name = patient_name; }
}
