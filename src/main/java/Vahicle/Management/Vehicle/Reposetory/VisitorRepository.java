package Vahicle.Management.Vehicle.Reposetory;

import Vahicle.Management.Vehicle.Entity.Visitors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface VisitorRepository extends JpaRepository<Visitors,Integer> {


    Optional<Visitors> findByVehicleRegistrationNo(String vehicleRegistrationNo);


    List<Visitors> findByVisitorTypeIn(List<Visitors.VisitorType> visitorTypes);


}



