package com.example.hospital_management.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ward {
    private int wardNumber;
    private String wardType;
    private int capacity;
}
