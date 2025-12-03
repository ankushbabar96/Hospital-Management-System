package Anks.Hospital.Services;


import Anks.Hospital.entity.Insurance;
import Anks.Hospital.entity.Patient;
import Anks.Hospital.repository.InsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsuranceService {
    @Autowired
    private InsuranceRepository insuranceRepository;

    @Autowired
    private PatientService patientService;

    public Insurance add(Insurance i) {
        return insuranceRepository.save(i);
    }

    public Patient assign(Long patientId, Long insuranceId) {

        Patient p = patientService.get(patientId);
        Insurance i = insuranceRepository.findById(insuranceId).orElseThrow();

        p.setInsurance(i);
        i.setPatient(p);

        return patientService.add(p);
    }

    public List<Insurance>all(){
        return insuranceRepository.findAll();
    }
}
