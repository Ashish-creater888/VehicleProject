package Vahicle.Management.Vehicle.Reposetory;

import Vahicle.Management.Vehicle.Entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResidentReposatory extends JpaRepository<Resident,Integer> {


    Object findByVehicleRegistrationNo(String regNo);
}
