package Vahicle.Management.Vehicle.IMPLService;

import Vahicle.Management.Vehicle.DTO.VisitorResidentDTO;
import Vahicle.Management.Vehicle.Entity.Visitors;
import Vahicle.Management.Vehicle.Reposetory.ResidentReposatory;
import Vahicle.Management.Vehicle.Reposetory.VisitorRepository;
import Vahicle.Management.Vehicle.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
;

@Service
public class ServiceIMPL implements VehicleService {

    @Autowired
    private VisitorRepository visitorReposatory;

    @Autowired
    private ResidentReposatory residentReposatory;

    @Override
    public Visitors AddVisitors(Visitors visitors) {
        return visitorReposatory.save(visitors);
    }


    //there is mistake you will check yesterday all solve the problem

    @Override
    public VisitorResidentDTO getDetailsByVehicleNo(String vehicleRegistrationNo) {

        Visitors visitor = visitorReposatory
                .findByVehicleRegistrationNo(vehicleRegistrationNo)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        VisitorResidentDTO dto = new VisitorResidentDTO();
        dto.setVisitorId(visitor.getId());
        dto.setVisitorName(visitor.getVisitorName());
        dto.setVehicleName(visitor.getVehicleName());
        dto.setVehicleRegistrationNo(visitor.getVehicleRegistrationNo());
        dto.setVisitPurpose(visitor.getVisitPurpose());
        return dto;
    }
    @Override
    public Visitors getVehicleNo(String vehicleRegistrationNo) {
        Visitors update =visitorReposatory.findByVehicleRegistrationNo(vehicleRegistrationNo)
                .orElseThrow(()->new RuntimeException("does not file vehile no"));
         update.setTimeOut(LocalDateTime.now());
        return visitorReposatory.save(update);
    }

    @Override
    public List<Visitors> getVisitorsByType(List<Visitors.VisitorType> visitorTypes) {
        if (visitorTypes == null || visitorTypes.isEmpty()) {
            return visitorReposatory.findAll();
        }
        return visitorReposatory.findByVisitorTypeIn(visitorTypes);
    }

    @Override
    public String calculateVisitDuration(String vehicleNo) {

        Visitors visitor = visitorReposatory
                .findByVehicleRegistrationNo(vehicleNo)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        LocalDateTime timeIn = visitor.getTimeIn();
        LocalDateTime timeOut = visitor.getTimeOut();

        if (timeIn == null || timeOut == null) {
            return "00:00";
        }

        Duration duration = Duration.between(timeIn, timeOut);

        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;

        return String.format("%02d:%02d", hours, minutes);
    }

    @Override
    public Visitors VisitingTime(Visitors visitors) {
        Vahicle.Management.Vehicle.Entity.Visitors gettime =visitorReposatory.save(visitors);
        return gettime ;
    }


}
