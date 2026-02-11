package Vahicle.Management.Vehicle.Entity;

import jakarta.persistence.*;

import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Table(name = "visitors")
public class Visitors {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String visitorName;

    private String vehicleName;

    private String vehicleRegistrationNo;

    private String visitPurpose;

    private LocalDateTime timeIn;

    private LocalDateTime timeOut;

    private Long phNo;

    private Boolean isActiveVisitor;

    public enum VisitorType {
        RESIDENT,
        GUEST
    }
    @Transient  // optional, if you don't want to store in DB directly
    private Duration visitDuration;

    public Duration getVisitDuration() {
        return visitDuration;
    }

    public void setVisitDuration(Duration visitDuration) {
        this.visitDuration = visitDuration;
    }

    @Enumerated(EnumType.STRING)
    private VisitorType visitorType;

    public VisitorType getVisitorType() {
        return visitorType;
    }

    public void setVisitorType(VisitorType visitorType) {
        this.visitorType = visitorType;
    }

    public Boolean getActiveVisitor() {
        return isActiveVisitor;
    }

    public void setActiveVisitor(Boolean activeVisitor) {
        isActiveVisitor = activeVisitor;
    }

    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;

    /* ---------- Getters & Setters ---------- */

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getVehicleRegistrationNo() {
        return vehicleRegistrationNo;
    }

    public void setVehicleRegistrationNo(String vehicleRegistrationNo) {
        this.vehicleRegistrationNo = vehicleRegistrationNo;
    }

    public String getVisitPurpose() {
        return visitPurpose;
    }

    public void setVisitPurpose(String visitPurpose) {
        this.visitPurpose = visitPurpose;
    }

    public LocalDateTime getTimeIn() {
        return timeIn;
    }

    public void setTimeIn(LocalDateTime timeIn) {
        this.timeIn = timeIn;
    }

    public LocalDateTime getTimeOut() {
        return timeOut;
    }

    public void setTimeOut(LocalDateTime timeOut) {
        this.timeOut = timeOut;
    }

    public Long getPhNo() {
        return phNo;
    }

    public void setPhNo(Long phNo) {
        this.phNo = phNo;
    }

    public Boolean getIsActiveVisitor() {
        return isActiveVisitor;
    }

    public void setIsActiveVisitor(Boolean activeVisitor) {
        isActiveVisitor = activeVisitor;
    }



    public Resident getResident() {
        return resident;
    }

    public void setResident(Resident resident) {
        this.resident = resident;
    }
}
