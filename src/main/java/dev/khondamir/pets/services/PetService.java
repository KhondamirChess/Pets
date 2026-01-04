package dev.khondamir.pets.services;

import dev.khondamir.pets.model.PetDto;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PetService {
    private final AtomicLong idCounter = new AtomicLong(1);
    private final Map<Long, PetDto> petsMap = new HashMap<>();

    public List<PetDto> getAllPets() {
        return petsMap.values().stream().toList();
    }

    public PetDto createPet(PetDto petToCreate) {
        Long newId = idCounter.getAndIncrement();
        PetDto newPet = new PetDto(newId, petToCreate.name());
        petsMap.put(newId, newPet);
        return newPet;
    }

    public PetDto getPetById(Long id) {
        return petsMap.get(id);
    }

    public PetDto updatePet(
            Long id,
            PetDto petToUpdate
    ) {
        if (!petsMap.containsKey(id)) {
            throw new NoSuchElementException("Pet not found with id=%s".formatted(id));
        }
        PetDto updatedPet = new PetDto(id, petToUpdate.name());
        petsMap.put(id, updatedPet);
        return updatedPet;
    }

    public void deletePet(Long id) {
        var result = petsMap.remove(id);
        if (result == null) {
            throw new NoSuchElementException("Pet not found with id=%s".formatted(id));
        }
    }
}
