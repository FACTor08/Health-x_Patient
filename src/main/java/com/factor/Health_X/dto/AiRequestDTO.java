package com.factor.Health_X.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record AiRequestDTO (String chatId,
                            Double latitude,
                            Double longitude,
                            String prompt,
                            List<String> allergies){}
