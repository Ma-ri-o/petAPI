package com.example.petapi.controller;

import com.example.petapi.dto.AddPetResponseDTO;
import com.example.petapi.dto.ErrorResponseDTO;
import com.example.petapi.dto.PetRequestDTO;
import com.example.petapi.dto.PetResponseDTO;
import com.example.petapi.service.PetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/pet")
@RequiredArgsConstructor
@Tag(name = "Pet", description = "Operaciones sobre mascotas vía PetStore")
public class PetController {

    private final PetService petService;

    @GetMapping("/{petId}")
    @Operation(summary = "Buscar mascota por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(schema = @Schema(implementation = PetResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "No encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "502", description = "Error en API externa",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<PetResponseDTO> getPetById(
            @Parameter(description = "ID de la mascota", required = true, example = "10000023")
            @PathVariable Long petId) {
        log.info("[PetController] GET /api/pet/{}", petId);
        return ResponseEntity.ok(petService.getPetById(petId));
    }

    @PostMapping
    @Operation(summary = "Agregar nueva mascota")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Creada",
                    content = @Content(schema = @Schema(implementation = AddPetResponseDTO.class))),
            @ApiResponse(responseCode = "502", description = "Error en API externa",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<AddPetResponseDTO> addPet(@RequestBody PetRequestDTO request) {
        log.info("[PetController] POST /api/pet - name: {}", request.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.addPet(request));
    }
}
