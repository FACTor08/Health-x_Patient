package com.factor.Health_X.dto;

import com.factor.Health_X.patient.Gender;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
public class ResponseDTO {

    private String id;
    private String patientImageUrl;
    private String firstName;
    private String lastName;
    private String otherName;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    private LocalDate birthDate;
    private double bmi;
    private String phoneNumber;
}
