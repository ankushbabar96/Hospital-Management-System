package Anks.Hospital.Services;

import Anks.Hospital.entity.Doctor;
import Anks.Hospital.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor add(Doctor d) {
        return doctorRepository.save(d);
    }

    public List<Doctor> all() {
        return doctorRepository.findAll();
    }

    public Doctor get(Long id) {
        return doctorRepository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        doctorRepository.deleteById(id);
    }

}
