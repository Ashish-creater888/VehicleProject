package Vahicle.Management.Vehicle.Vehicle;

import Vahicle.Management.Vehicle.DTO.VisitorResidentDTO;
import Vahicle.Management.Vehicle.Entity.Visitors;
import Vahicle.Management.Vehicle.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/visitors")
public class VisitorController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/savedvisitors")
    public Visitors saveVisitor(@RequestBody Visitors visitors) {
        return vehicleService.AddVisitors(visitors);
    }

    @GetMapping("/getDetailByRegNo/{vehicleRegistrationNo}")
    public VisitorResidentDTO getDetail(
            @PathVariable("vehicleRegistrationNo") String vehicleRegistrationNo) {

        return vehicleService.getDetailsByVehicleNo(vehicleRegistrationNo);
    }
    @PatchMapping("/exit-time/{vehicleRegistrationNo}")
    public Visitors updateExitTime(@PathVariable String vehicleRegistrationNo) {

        return vehicleService.getVehicleNo(vehicleRegistrationNo);
    }
    @GetMapping("/byType")
    public List<Visitors> getVisitorsByType(@RequestParam(required = false) List<Visitors.VisitorType> types) {
        return vehicleService.getVisitorsByType(types);
    }
    @GetMapping("/duration/{vehicleNo}")
    public String getVisitDuration(
            @PathVariable String vehicleNo) {

        return vehicleService.calculateVisitDuration(vehicleNo);
    }


}
