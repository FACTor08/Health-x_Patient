package com.factor.Health_X.controller;


import com.factor.Health_X.dto.*;
import com.factor.Health_X.service.RecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/e-patient")
public class RecordController {
    private final RecordService service;

    @PreAuthorize("hasRole('Patient')")
    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseDTO> newPatient(@ModelAttribute PatientRequestDTO data,
                                                  @RequestPart("image") MultipartFile image) throws IOException {
        ResponseDTO logic = service.newPatient(image, data);
        return ResponseEntity.ok(logic);
    }

    @PreAuthorize("hasRole('Patient')")
    @GetMapping("/user/profile/summary")
    public ResponseEntity<ResponseDTO> getDataSummary(Authentication auth)
    {
        String id = auth.getName();
        return ResponseEntity.ok(service.patientDataSummary(id));
    }

    @PreAuthorize("hasRole('Patient')")
    @GetMapping("/user/full_profile")
    public ResponseEntity<PatientProfileDTO> getData(Authentication auth)
    {
    String id = auth.getName();
        return ResponseEntity.ok(service.patientData(id));
    }
    @PreAuthorize("hasRole('Patient')")
    @PostMapping("/aiChatBot")
    public ResponseEntity<AiResponseDTO> aiChatBot(Authentication auth, @RequestBody AiRequestDTO text) {
        String id = auth.getName();
        AiResponseDTO prompt = service.aiChat(id, text);
        return ResponseEntity.ok(prompt);
    }
}