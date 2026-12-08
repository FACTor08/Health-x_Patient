package com.factor.Health_X.dto;

import com.factor.Health_X.patient.Gender;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
public class PatientProfileDTO {

    private String id;
    private String patientImageUrl;
    private String firstName;
    private String lastName;
    private String otherName;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    private LocalDate birthDate;
    private double height;
    private double weight;
    private double bmi;
    private String genoType;
    private String bloodType;
    private String phoneNumber;
    private String emergencyContact;
    private List<String> allergies;
    private LocalDateTime createdAt;
}
