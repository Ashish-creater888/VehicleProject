package Vahicle.Management.Vehicle.Reposetory;


import Vahicle.Management.Vehicle.Entity.Vehicles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface   VehicleReposatory extends JpaRepository<Vehicles,Long> {
}
