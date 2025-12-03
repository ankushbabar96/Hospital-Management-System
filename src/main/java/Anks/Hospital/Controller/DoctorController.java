package Anks.Hospital.Controller;

import Anks.Hospital.Services.DoctorService;
import Anks.Hospital.entity.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @PostMapping("/add/doctor")
    public Doctor add(@RequestBody Doctor d){
        return doctorService.add(d);
    }

    @GetMapping("/get/doctor")
    public List<Doctor> all(){
        return doctorService.all();
    }

    @PutMapping("/update/doctor/{id}")
    public Doctor getDoctor(@PathVariable Long id,@RequestBody Doctor udoctor){
        Doctor d=doctorService.get(id);
        d.setName(udoctor.getName());
        d.setSpecialization(udoctor.getSpecialization());
        return doctorService.add(d);
    }

    @DeleteMapping("/delete/doctor")
    public void deleteDoctor(@PathVariable Long id){
        doctorService.delete(id);
        System.out.println("Delete Doctor Sucessfully");
    }
}
