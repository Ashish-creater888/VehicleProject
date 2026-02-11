package Vahicle.Management.Vehicle.Service;


import Vahicle.Management.Vehicle.DTO.VisitorResidentDTO;
import Vahicle.Management.Vehicle.Entity.Visitors;


import java.util.List;

public  interface VehicleService {

   Visitors AddVisitors(Visitors visitors);

    VisitorResidentDTO getDetailsByVehicleNo(String vehicleRegistrationNo);

    Visitors getVehicleNo (String vehicleRegistrationNo);

    List<Visitors> getVisitorsByType(List<Visitors.VisitorType> visitorType);

    String calculateVisitDuration(String vehicleNo);

    Visitors VisitingTime(Visitors visitors);
}



