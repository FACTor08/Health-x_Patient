package com.factor.Health_X.mapper;

import com.factor.Health_X.dto.PatientProfileDTO;
import com.factor.Health_X.dto.PatientRequestDTO;
import com.factor.Health_X.dto.ResponseDTO;
import com.factor.Health_X.patient.Gender;
import com.factor.Health_X.patient.PatientRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class PatientMapper {


    public String maskNumber(String phone) {
        if (phone.length() != 11) {
            throw new IllegalArgumentException("phone number must be 11 digits (080.....)");
        }
        return phone.substring(0, 4) + "****" + phone.substring(phone.length() - 3);
    }

    public PatientRecord recordMapper(Map<String, Object> image, PatientRequestDTO patient) {
        PatientRecord patientRecord = new PatientRecord();

        if (patient.getFirstName() == null || patient.getLastName() == null) {
            throw new IllegalArgumentException("Missing Firstname/Lastname");
        } else {
            patientRecord.setFirstName(patient.getFirstName());
            patientRecord.setLastName(patient.getLastName());
        }

        patientRecord.setOtherName(patient.getOtherName());

        patientRecord.setPatientImageUrl((String) image.get("secure_url"));
        patientRecord.setImagePublicId((String) image.get("public_id"));

        patientRecord.setBirthDate(patient.getBirthDate());

        if (patient.getGender().equalsIgnoreCase("Male")) {
            patientRecord.setGender(Gender.MALE);
        } else if (patient.getGender().equalsIgnoreCase("Female")) {
            patientRecord.setGender(Gender.FEMALE);
        } else {
            throw new IllegalArgumentException("Gender must be either male or female");
        }

        if (patient.getGenoType() == null) {
            patientRecord.setGenoType("N/A");
        }
        patientRecord.setGenoType(patient.getGenoType().toUpperCase());
        if (patient.getBloodType() == null) {
            patientRecord.setBloodType("N/A");
        }
        patientRecord.setBloodType(patient.getBloodType().toUpperCase());


        boolean weight, height;
        height = patient.getHeight() != 0.0;
        weight = patient.getWeight() != 0.0;

        if (height) {
            patientRecord.setHeight(patient.getHeight());
        } else {
            patientRecord.setHeight(0.0);
        }
        if (weight) {
            patientRecord.setWeight(patient.getWeight());
        } else {
            patientRecord.setWeight(0.0);
        }

        patientRecord.setBmi(patient.getWeight() / Math.pow(patient.getHeight() / 100.0, 2));
        patientRecord.setPhoneNumber(patient.getPhoneNumber());
        patientRecord.setAllergies(patient.getAllergies());
        patientRecord.setEmergencyContact(patient.getEmergencyContact());
        patientRecord.setCreatedAt(LocalDate.now());
        return patientRecord;

    }

    public ResponseDTO publicProfile(PatientRecord data) {
        return ResponseDTO.builder()
                .id(data.getId())
                .patientImageUrl(data.getPatientImageUrl())
                .firstName(data.getFirstName())
                .lastName(data.getLastName())
                .otherName(data.getOtherName())
                .gender(data.getGender())
                .bmi(data.getBmi())
                .birthDate(data.getBirthDate())
                .phoneNumber(maskNumber(data.getPhoneNumber()))
                .build();
    }

    public PatientProfileDTO privateProfile(PatientRecord data) {

        return PatientProfileDTO.builder()
                .id(data.getId())
                .patientImageUrl(data.getPatientImageUrl())
                .firstName(data.getFirstName())
                .otherName(data.getOtherName())
                .lastName(data.getLastName())
                .gender(data.getGender())
                .height(data.getHeight())
                .weight(data.getWeight())
                .bmi(data.getBmi())
                .genoType(data.getGenoType())
                .bloodType(data.getBloodType())
                .allergies(data.getAllergies())
                .birthDate(data.getBirthDate())
                .phoneNumber(data.getPhoneNumber())
                .emergencyContact(data.getEmergencyContact())
                .createdAt(LocalDateTime.now())
                .build();
    }
}