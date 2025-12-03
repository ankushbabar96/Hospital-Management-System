package Anks.Hospital.Services;

import Anks.Hospital.entity.Patient;
import Anks.Hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    PatientService(PatientRepository patientRepository){
        this.patientRepository=patientRepository;
    }

    public Patient add(Patient p){
        return patientRepository.save(p);
    }

    public List<Patient> all() {
        return patientRepository.findAll();
    }

    public Patient get(Long id) {
        return patientRepository.findById(id).orElseThrow();
    }
}
