package com.example.hospital_management.controller;

import com.example.hospital_management.model.Doctor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/doctor/api")
public class Doctor_Controller {

    //here we are storing the doctor data inside hashmap
    Map<Integer, Doctor> doctorMap = new HashMap<>();

    @PostMapping("/save")
    public void saveDoctor(){

    }

}
