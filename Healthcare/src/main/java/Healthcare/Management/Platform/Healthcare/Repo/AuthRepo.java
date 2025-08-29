package Healthcare.Management.Platform.Healthcare.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Healthcare.Management.Platform.Healthcare.Model.LoginModel;

@Repository
public interface AuthRepo extends JpaRepository<LoginModel, Integer> {
    LoginModel findByMobnoAndPassword(String mobno, String password);
}
