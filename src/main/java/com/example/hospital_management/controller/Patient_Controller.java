package com.example.hospital_management.controller;

import com.example.hospital_management.model.Patient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/patient/api")
public class Patient_Controller {
    Map<Integer, Patient> patientMap = new HashMap<>();

    @PostMapping("/save")
    public String savePatient(@RequestBody Patient patientRequest){
        patientMap.put(patientRequest.getPatientId(), patientRequest);
        return "Saved Patient Details";
    }
}
