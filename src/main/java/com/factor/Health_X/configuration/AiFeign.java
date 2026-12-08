package com.factor.Health_X.configuration;

import com.factor.Health_X.dto.AiRequestDTO;
import com.factor.Health_X.dto.AiResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("AI-COMPANION")
public interface AiFeign {
    @PostMapping("/health-xai")
   ResponseEntity<AiResponseDTO> chatClient(@RequestBody AiRequestDTO requestDTO);
}
