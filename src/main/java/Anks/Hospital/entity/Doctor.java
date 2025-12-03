package Anks.Hospital.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String specialization;

    @OneToMany(mappedBy = "doctor",cascade=CascadeType.ALL)
    List<Appointment>appointmentList=new ArrayList<>();
}
