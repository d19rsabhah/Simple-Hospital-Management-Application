package com.example.hospital_management.controller;

import com.example.hospital_management.model.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/patient/api")
public class Patient_Controller {
    Map<Integer, Patient> patientMap = new HashMap<>();

    @PostMapping("/save")
    public String savePatient(@RequestBody Patient patientRequest){
        patientMap.put(patientRequest.getPatientId(), patientRequest);
        return "Saved Patient Details";
    }

    @GetMapping("/getAll")
    public Map<Integer, Patient> getAllPatients(){
        return patientMap;
    }

    @PutMapping("/update/{id}")
    public String updatePatient(@PathVariable int id, @RequestBody Patient updatedPatient){
        if(patientMap.containsKey(id)){
            patientMap.put(id, updatedPatient);
            return "Patient Updated";
        }
        return "Patient not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deletePatient(@PathVariable int id) {
        if (patientMap.containsKey(id)) {
            patientMap.remove(id);
            return "Patient Deleted";
        }
        return "Patient not found";
    }
}
