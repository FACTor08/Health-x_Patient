package com.factor.Health_X.patient;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor
public class PatientRecord {

    @Id
    private String id;

    //Basic Data
    private String patientImageUrl;
    private String imagePublicId;
    private String firstName;
    private String lastName;
    private String otherName;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    private String phoneNumber;
    private String emergencyContact;
    private LocalDate birthDate;

    //Other Data
    private double height;
    private double weight;
    private double bmi;
    private String genoType;
    private String bloodType;
    @ElementCollection
    private List<String> allergies;
    private LocalDate createdAt;

    //Location
    private Double Longitude;
    private Double Latitude;

    //AI
    private String chatId;
}
