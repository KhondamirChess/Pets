package dev.khondamir.pets.controller;

import dev.khondamir.pets.model.PetDto;
import dev.khondamir.pets.model.UserDto;
import dev.khondamir.pets.services.PetService;
import dev.khondamir.pets.services.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PetController {
    private static final Logger log = LoggerFactory.getLogger(PetController.class);

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/pets")
    public List<PetDto> allPets(){
        log.info("Get all pets");
        return petService.getAllPets();
    }

    @PostMapping("/pets")
    public ResponseEntity<PetDto> createPet(
            @RequestBody @Valid PetDto petDto
    ) {
        log.info("Create pet {}", petDto);
        var createdPet = petService.createPet(petDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("my-header", "123")
                .body(createdPet);
    }

    @GetMapping("/pets/{id}")
    public PetDto getPetById(@PathVariable Long id) {
        log.info("Get pet by id {}", id);
        return petService.getPetById(id);
    }

    @PutMapping("/pets/{id}")
    public PetDto UpdatePet(
            @PathVariable Long id,
            @RequestBody @Valid PetDto petDto
    ) {
        log.info("Update pet {}", petDto);
        return petService.updatePet(id, petDto);
    }

    @DeleteMapping("pets/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        log.info("Delete pet {}", id);
        petService.deletePet(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}
