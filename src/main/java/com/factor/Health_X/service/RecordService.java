package com.factor.Health_X.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.factor.Health_X.configuration.AiFeign;
import com.factor.Health_X.configuration.FeignId;
import com.factor.Health_X.dto.*;
import com.factor.Health_X.exception.PatientNotFoundException;
import com.factor.Health_X.mapper.PatientMapper;
import com.factor.Health_X.patient.PatientRecord;
import com.factor.Health_X.repository.PatientFile;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class RecordService {
    private final Cloudinary cloudinary;
    private final PatientMapper mapper;
    private final PatientFile repo;
    private final FeignId feignId;
    private final AiFeign feign;

    public ResponseDTO newPatient(MultipartFile image, PatientRequestDTO data) throws IOException {
    log.info("Registering new Patient {} {}", data.getLastName(), data.getFirstName());
        if(image == null || image.isEmpty()){
            log.warn("image is empty");
            throw new IllegalArgumentException("no image file");
        }
        if (!List.of("image/jpeg","image/png").contains(image.getContentType())){
            throw new IllegalArgumentException("file type not supported");
        }
        log.info("uploading user: {} image to cloudinary", data.getFirstName());
        Map<String, Object> imageFinal = cloudinary.uploader().upload(image.getBytes(), ObjectUtils.asMap(
        "resource_type", "image",
        "folder", "health_x/image"));

        PatientRecord record = mapper.recordMapper(imageFinal,data);
        String id = feignId.getPatientId().getBody();
        record.setId(id);
        PatientRecord saved = repo.save(record);

    return mapper.publicProfile(saved);
    }

    public ResponseDTO patientDataSummary(String id){
        log.info("retrieving {}'s data summary", id);
        PatientRecord patientRecord = repo.findById(id)
                .orElseThrow(()-> new PatientNotFoundException("patient_id not found"));
        return mapper.publicProfile(patientRecord);
    }

      public PatientProfileDTO patientData(String id){
        PatientRecord patientRecord = repo.findById(id)
                .orElseThrow(()-> new PatientNotFoundException("patient_id not found"));
        return mapper.privateProfile(patientRecord);
      }

      public AiResponseDTO aiChat(String userId, AiRequestDTO aiDto){
        PatientRecord patient = repo.findById(userId)
                        .orElseThrow(()-> new PatientNotFoundException("patient_id not found"));

            AiRequestDTO dto = AiRequestDTO.builder()
                    .allergies(patient.getAllergies())
                    .longitude(patient.getLongitude())
                    .latitude(patient.getLatitude())
                    .prompt(aiDto.prompt())
                    .chatId(patient.getChatId())
                    .build();

          return feign.chatClient(dto).getBody();
      }
}
