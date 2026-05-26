package com.example.petapi.repository;

import com.example.petapi.dto.PetRequestDTO;
import com.example.petapi.entity.Pet;

public interface PetRepository {

    Pet findById(Long petId);
    Pet save(PetRequestDTO request);
}
