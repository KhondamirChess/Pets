package dev.khondamir.pets.services;

import dev.khondamir.pets.model.PetDto;
import dev.khondamir.pets.model.UserDto;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final AtomicLong idCounter = new AtomicLong(1);
    private final Map<Long, UserDto> usersMap = new HashMap<>();
    private final PetService petService;


    public UserService(PetService petService) {
        this.petService = petService;
    }

    public List<UserDto> allUsers() {
        return usersMap.values().stream().toList();
    }

    public UserDto createUser(UserDto userToCreate) {
        Long newId = idCounter.getAndIncrement();
        List<PetDto> petsWithId = userToCreate.pets().stream()
                .map(petService::createPet)
                .toList();

        var newUser = new UserDto(
                newId,
                userToCreate.name(),
                userToCreate.email(),
                userToCreate.age(),
                petsWithId
        );
        usersMap.put(newId, newUser);
        return newUser;
    }

    public UserDto getUserById(Long id) {
        return usersMap.get(id);
    }

    public UserDto updateUser(
            Long id,
            UserDto userToUpdate
    ) {
        if (!usersMap.containsKey(id)) {
            throw new NoSuchElementException("User not found with id=%s".formatted(id));
        }
        List<PetDto> petsWithId = userToUpdate.pets().stream()
                .map(pet -> pet.id() == null ? petService.createPet(pet) : pet)
                .toList();

        var updatedUser = new UserDto(
                id,
                userToUpdate.name(),
                userToUpdate.email(),
                userToUpdate.age(),
                petsWithId
        );
        usersMap.put(id, updatedUser);
        return updatedUser;
    }

    public void deleteUser(Long id) {
        var result = usersMap.remove(id);
        if (result == null) {
            throw new NoSuchElementException("User not found with id=%s".formatted(id));
        }
    }
}
