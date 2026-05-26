package com.example.petapi.mapper;

import com.example.petapi.dto.AddPetResponseDTO;
import com.example.petapi.dto.PetResponseDTO;
import com.example.petapi.entity.Pet;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PetMapper {

    public PetResponseDTO toResponseDTO(Pet pet) {
        return PetResponseDTO.builder()
                .id(pet.getId())
                .name(pet.getName())
                .status(pet.getStatus())
                .build();
    }

    public AddPetResponseDTO toAddResponseDTO(
            Pet pet,
            String transactionId,
            LocalDateTime dateCreated
    ) {

        return AddPetResponseDTO.builder()
                .id(pet.getId())
                .name(pet.getName())
                .status(pet.getStatus())
                .transactionId(transactionId)
                .dateCreated(dateCreated)
                .build();
    }
}
