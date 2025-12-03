package Anks.Hospital.Controller;

import Anks.Hospital.Services.InsuranceService;
import Anks.Hospital.entity.Insurance;
import Anks.Hospital.entity.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public class InsuranceController  {
   @Autowired
    private InsuranceService insuranceService;

   @PostMapping("/add/insurance")
    public Insurance add(@RequestBody Insurance i){
       return insuranceService.add(i);
    }

    @PostMapping("/assign/insurance ")
    public Patient assign(
            @RequestParam Long patientId,
            @RequestParam Long insuranceId) {
        return insuranceService.assign(patientId, insuranceId);
    }

    @GetMapping
    public List<Insurance> all() {
        return insuranceService.all();
    }
}
