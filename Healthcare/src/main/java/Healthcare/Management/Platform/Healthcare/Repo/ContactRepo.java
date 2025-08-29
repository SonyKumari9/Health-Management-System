package Healthcare.Management.Platform.Healthcare.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Healthcare.Management.Platform.Healthcare.Model.ContactModel;

@Repository
public interface ContactRepo extends JpaRepository<ContactModel, Integer>{

}
