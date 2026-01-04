package dev.khondamir.pets.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserDto(
        @Null
        Long id,

        @Size(max = 30)
        @NotBlank
        String name,

        @Size(max = 40)
        @NotBlank
        @Email
        String email,

        @Min(0)
        @NotNull
        @Max(100)
        Integer age,

        @NotNull
        @Valid
        List<PetDto> pets
) {

}