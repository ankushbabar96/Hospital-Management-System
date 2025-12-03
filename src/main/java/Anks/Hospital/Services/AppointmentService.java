package Anks.Hospital.Services;


import Anks.Hospital.entity.Appointment;
import Anks.Hospital.entity.Doctor;
import Anks.Hospital.entity.Patient;
import Anks.Hospital.repository.AppointmentRepository;
import Anks.Hospital.repository.DoctorRepository;
import Anks.Hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    public Appointment book(Long patientId, Long doctorId, Appointment a){
        Patient p = patientService.get(patientId);
        Doctor d = doctorService.get(doctorId);

        a.setPatient(p);
        a.setDoctor(d);

        p.getAppointmentList().add(a);
        d.getAppointmentList().add(a);

        return appointmentRepository.save(a);

    }

    public List<Appointment> all() {
        return appointmentRepository.findAll();
    }

}
