package com.example.petapi.service;

import com.example.petapi.dto.AddPetResponseDTO;
import com.example.petapi.dto.PetRequestDTO;
import com.example.petapi.dto.PetResponseDTO;
import com.example.petapi.entity.Pet;
import com.example.petapi.mapper.PetMapper;
import com.example.petapi.repository.PetRepository;
import com.example.petapi.util.TransactionUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {
    private final PetRepository petRepository; // depende del contrato, no del cliente HTTP
    private final PetMapper petMapper;

    @Override
    public PetResponseDTO getPetById(Long petId) {
        log.info("[PetServiceImpl] Buscando pet con id: {}", petId);

        Pet pet = petRepository.findById(petId);

        // Requerimiento: pinta en consola antes de retornar
        log.info("[PetServiceImpl] Pet obtenida => id={}, name={}, status={}",
                pet.getId(), pet.getName(), pet.getStatus());

        return petMapper.toResponseDTO(pet);
    }

    @Override
    public AddPetResponseDTO addPet(PetRequestDTO request) {
        log.info("[PetServiceImpl] Creando pet: name={}, status={}", request.getName(), request.getStatus());

        Pet savedPet = petRepository.save(request);

        // Requerimiento: pinta en consola antes de retornar
        log.info("[PetServiceImpl] Pet creada en PetStore => id={}, name={}, status={}",
                savedPet.getId(), savedPet.getName(), savedPet.getStatus());

        // Requerimientos: transactionId (UUIDv4) y dateCreated (fecha actual del sistema)
        String transactionId = TransactionUtil.generateTransactionId();
        LocalDateTime dateCreated = TransactionUtil.getCurrentDateTime();

        log.info("[PetServiceImpl] transactionId={} | dateCreated={}", transactionId, dateCreated);

        return petMapper.toAddResponseDTO(savedPet, transactionId, dateCreated);
    }
}
