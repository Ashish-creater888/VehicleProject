package Vahicle.Management.Vehicle.Entity;

import jakarta.persistence.*;

import java.util.List;
@Entity
@Table(name = "resident")
public class Resident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id ;

    private  String Fname ;

    private String Lname ;

    private String FlatNo;

    private Long MobileNo;

    public String getVehicleRegistrationNo() {
        return vehicleRegistrationNo;
    }

    public void setVehicleRegistrationNo(String vehicleRegistrationNo) {
        this.vehicleRegistrationNo = vehicleRegistrationNo;
    }

    private String email ;

    private String vehicleRegistrationNo;

    private enum ResidentTYpe {
        TENANT,OWNER
    }

    @OneToMany(mappedBy = "resident", cascade = CascadeType.ALL)
    private List<Visitors> visitorList;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFname() {
        return Fname;
    }

    public void setFname(String fname) {
        Fname = fname;
    }

    public String getLname() {
        return Lname;
    }

    public void setLname(String lname) {
        Lname = lname;
    }

    public String getFlatNo() {
        return FlatNo;
    }

    public void setFlatNo(String flatNo) {
        FlatNo = flatNo;
    }

    public Long getMobileNo() {
        return MobileNo;
    }

    public void setMobileNo(Long mobileNo) {
        MobileNo = mobileNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }






    @Override
    public String toString() {
        return "Resident{" +
                "id=" + id +
                ", Fname='" + Fname + '\'' +
                ", Lname='" + Lname + '\'' +
                ", FlatNo='" + FlatNo + '\'' +
                ", MobileNo=" + MobileNo +
                ", email='" + email + '\'' +

                '}';
    }
}
