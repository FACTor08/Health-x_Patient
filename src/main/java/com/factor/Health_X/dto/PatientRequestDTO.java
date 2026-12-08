package com.factor.Health_X.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class PatientRequestDTO {

    private String firstName;
    private String lastName;
    private String otherName;
    @JsonFormat(pattern = "dd/MM/yyyy")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate birthDate;
    private String gender;
    private double height;
    private double weight;
    private String genoType;
    private String bloodType;
    private String phoneNumber;
    private String emergencyContact;
    private List<String> allergies;

}
