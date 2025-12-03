package Anks.Hospital.Controller;


import Anks.Hospital.Services.PatientService;
import Anks.Hospital.entity.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PatientController {
    @Autowired
     private PatientService patientService;

    @PostMapping("/add/patient")
    public Patient add(@RequestBody Patient p){
        return patientService.add(p);
    }

    @GetMapping("/get/patient")
    public List<Patient> all(){
        return patientService.all();
    }
}
