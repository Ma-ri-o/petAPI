package com.example.petapi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Builder
@Data
public class AddPetResponseDTO {
    @Schema(example = "12345")
    private Long id;

    @Schema(example = "doggie")
    private String name;

    @Schema(example = "available")
    private String status;

    @Schema(description = "ID de transacción UUIDv4", example = "550e8400-e29b-41d4-a716-446655440000")
    private String transactionId;

    @Schema(description = "Fecha de creación del registro")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dateCreated;
}