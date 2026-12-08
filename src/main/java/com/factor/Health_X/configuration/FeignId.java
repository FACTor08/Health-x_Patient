package com.factor.Health_X.configuration;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient("SECURITY")
public interface FeignId {
    @GetMapping("/auth/patientId")
    ResponseEntity<String> getPatientId();


}