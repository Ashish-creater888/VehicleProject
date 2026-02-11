package Vahicle.Management.Vehicle.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name = "vehicles")
public class Vehicles {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getRegistrationNumber() {
        return RegistrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        RegistrationNumber = registrationNumber;
    }

    public String getVname() {
        return Vname;
    }

    public void setVname(String vname) {
        Vname = vname;
    }

    public String getColor() {
        return Color;
    }

    public void setColor(String color) {
        Color = color;
    }

    public LocalDateTime getAssociatedActivate() {
        return AssociatedActivate;
    }

    public void setAssociatedActivate(LocalDateTime associatedActivate) {
        AssociatedActivate = associatedActivate;
    }

    public LocalDateTime getAssociatedDeactivation() {
        return AssociatedDeactivation;
    }

    public void setAssociatedDeactivation(LocalDateTime associatedDeactivation) {
        AssociatedDeactivation = associatedDeactivation;
    }

    public Boolean getReactivestreams() {
        return reactivestreams;
    }

    public void setReactivestreams(Boolean reactivestreams) {
        this.reactivestreams = reactivestreams;
    }

    public Resident getResident() {
        return resident;
    }

    public void setResident(Resident resident) {
        this.resident = resident;
    }

    private String RegistrationNumber;

    private String Vname;

    private String Color;

    private enum type {
        CAR,MOPED,BIKE
    }
    private LocalDateTime AssociatedActivate;

    private LocalDateTime AssociatedDeactivation;

    private Boolean reactivestreams;




    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;

    @Override
    public String toString() {
        return "Vehicles{" +
                "id=" + id +
                ", RegistrationNumber='" + RegistrationNumber + '\'' +
                ", Vname='" + Vname + '\'' +
                ", Color='" + Color + '\'' +
                ", AssociatedActivatedat=" + AssociatedActivate +
                ", AssociatedDeactivateddat=" + AssociatedDeactivation +
                ", isvehicleactive=" + reactivestreams +
                ", resident=" + resident +
                '}';
    }
}
