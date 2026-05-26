package com.example.petapi.service;

import com.example.petapi.dto.AddPetResponseDTO;
import com.example.petapi.dto.PetRequestDTO;
import com.example.petapi.dto.PetResponseDTO;

public interface PetService {
    PetResponseDTO getPetById(Long petId);
    AddPetResponseDTO addPet(PetRequestDTO request);
}
