package com.example.petapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class PetResponseDTO {

    @Schema(example = "10000023")
    private Long id;

    @Schema(example = "testingPet1")
    private String name;

    @Schema(example = "available")
    private String status;
}
