package com.example.petapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response de consulta de mascota")
public class PetRequestDTO {

    @Schema(description = "ID de la mascota", example = "0")
    private Long id;

    @Schema(description = "Nombre de la mascota", example = "doggie")
    private String name;

    @Schema(description = "Estado disponible", example = "available",
            allowableValues = {"available", "pending", "sold"})
    private String status;
}
