package Anks.Hospital.Controller;

import Anks.Hospital.Services.AppointmentService;
import Anks.Hospital.entity.Appointment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public class AppointmentController {

    private final AppointmentService appointmentService;

    AppointmentController(AppointmentService appointmentService){
        this.appointmentService=appointmentService;
    }

    @PostMapping("/book")
    public Appointment book(@RequestParam Long patientID, @RequestParam Long doctorId, @RequestBody Appointment a){
        return appointmentService.book(patientID,doctorId,a);
    }

    @GetMapping("/get/appointment")
    public List<Appointment> all() {
        return appointmentService.all();
    }
}
