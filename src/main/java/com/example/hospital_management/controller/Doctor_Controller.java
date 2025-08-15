package com.example.hospital_management.controller;

import com.example.hospital_management.model.Doctor;
import org.springframework.web.bind.annotation.*;

import javax.print.Doc;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/doctor/api")
public class Doctor_Controller {

    //here we are storing the doctor data inside hashmap
    Map<Integer, Doctor> doctorMap = new HashMap<>();

    // REquestbody  which takes the request from front end and passed it to the API

    @PostMapping("/save")
    public String saveDoctor(@RequestBody Doctor doctorRequest){
        doctorMap.put(doctorRequest.getDoctorId(), doctorRequest);
        return "Doctor Saved";
    }

    @GetMapping("/getAll")
    public Map<Integer, Doctor> getAllDoctors(){
        return doctorMap;
    }

    @PutMapping("/update/{id}")
    public String updateDoctor(@PathVariable int id, @RequestBody Doctor updatedDoctor){
        if(doctorMap.containsKey(id)){
            doctorMap.put(id, updatedDoctor);
            return "Doctor Updated";
        }
        return "Doctor Not Found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable int id){
        if(doctorMap.containsKey(id)){
            doctorMap.remove(id);
            return "Doctor Deleted";
        }
        return  "Doctor not found.";
    }

}
