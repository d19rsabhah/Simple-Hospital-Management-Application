package com.example.hospital_management.controller;

import com.example.hospital_management.model.Ward;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/ward/api")
public class Ward_Controller {

    Map<Integer, Ward> wardMap = new HashMap<>();

    @PostMapping("/save")
    public String saveWard(@RequestBody Ward wardRequest) {
        wardMap.put(wardRequest.getWardNumber(), wardRequest);
        return "Ward Saved";
    }

    @GetMapping("/get/{number}")
    public Ward getWard(@PathVariable int number) {
        return wardMap.get(number);
    }

    @GetMapping("/getAll")
    public Map<Integer, Ward> getAllWards() {
        return wardMap;
    }

    @PutMapping("/update/{number}")
    public String updateWard(@PathVariable int number, @RequestBody Ward updatedWard) {
        if (wardMap.containsKey(number)) {
            wardMap.put(number, updatedWard);
            return "Ward Updated";
        }
        return "Ward not found";
    }

    @DeleteMapping("/delete/{number}")
    public String deleteWard(@PathVariable int number) {
        if (wardMap.containsKey(number)) {
            wardMap.remove(number);
            return "Ward Deleted";
        }
        return "Ward not found";
    }
}