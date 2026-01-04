package dev.khondamir.pets.controller;

import dev.khondamir.pets.model.UserDto;
import dev.khondamir.pets.services.UserService;
import jakarta.validation.Valid;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDto> allUsers(){
        log.info("Get all users");
        return userService.allUsers();
    }

    @PostMapping("/users")
    public ResponseEntity<UserDto> createUser(
            @RequestBody @Valid UserDto userDto
    ) {
        log.info("Create user {}", userDto);
        var createdUser = userService.createUser(userDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("my-header", "123")
                .body(createdUser);
    }

    @GetMapping("/users/{id}")
    public UserDto userById(@PathVariable Long id) {
        log.info("Get user by id {}", id);
        return userService.getUserById(id);
    }

    @PutMapping("/users/{id}")
    public UserDto updateUserById(
            @PathVariable Long id,
            @RequestBody @Valid UserDto userDto
    ) {
        log.info("Update user {}", userDto);
        return userService.updateUser(id, userDto);
    }

    @DeleteMapping("users/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        log.info("Delete user {}", id);
        userService.deleteUser(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }


}
