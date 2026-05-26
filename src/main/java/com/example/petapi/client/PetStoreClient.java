package com.example.petapi.client;


import com.example.petapi.dto.PetRequestDTO;
import com.example.petapi.entity.Pet;
import com.example.petapi.exception.ExternalApiException;
import com.example.petapi.exception.PetNotFoundException;
import com.example.petapi.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Slf4j
@Repository
@RequiredArgsConstructor
public class PetStoreClient implements PetRepository {

    private final RestClient petStoreRestClient;

    @Override
    public Pet findById(Long petId) {
        log.info("[PetStoreClient] GET /pet/{}", petId);
        try {
            return petStoreRestClient.get()
                    .uri("/pet/{petId}", petId)
                    .retrieve()
                    .body(Pet.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new PetNotFoundException("Pet con id " + petId + " no encontrada en PetStore");
        } catch (RestClientException e) {
            throw new ExternalApiException("Error al consultar PetStore: " + e.getMessage());
        }
    }

    @Override
    public Pet save(PetRequestDTO request) {
        log.info("[PetStoreClient] POST /pet - name: {}", request.getName());
        try {
            return petStoreRestClient.post()
                    .uri("/pet")
                    .body(request)
                    .retrieve()
                    .body(Pet.class);
        } catch (RestClientException e) {
            throw new ExternalApiException("Error al crear mascota en PetStore: " + e.getMessage());
        }
    }
}
