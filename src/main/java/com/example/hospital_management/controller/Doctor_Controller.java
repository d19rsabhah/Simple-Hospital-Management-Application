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

    @GetMapping("/getDoctor/{doctorId}")
    public Object getDoctorById(@PathVariable int doctorId) {
        if (doctorMap.containsKey(doctorId)) {
            return doctorMap.get(doctorId);
        }
        return "Doctor does not exist with given ID: " + doctorId;
    }

    @GetMapping("/findByName")
    public Object getDoctorByName(@RequestParam("doctorName") String doctorName){
        for (Doctor d1 : doctorMap.values()){
            if(d1.getDoctorName().equals(doctorName)){
                return d1;
            }
        }
        return "Does not exist any Doctor with Name : " + doctorName;

    }

    @PutMapping("/update/{id}")
    public String updateDoctor(@PathVariable int id, @RequestBody Doctor updatedDoctor){
        if(doctorMap.containsKey(id)){
            doctorMap.put(id, updatedDoctor);
            return "Doctor Updated";
        }
        return "Doctor Not Found";
    }

    @PatchMapping("/update/{id}")
    public String updateDoctorUsingPatch(@PathVariable int id, @RequestParam("designation") String doctorDesignation){

        if(doctorMap.containsKey(id)){
            Doctor obj = doctorMap.get(id);
            obj.setDesignation(doctorDesignation);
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
