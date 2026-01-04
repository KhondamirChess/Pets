package dev.khondamir.pets.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;


@JsonInclude(JsonInclude.Include.NON_NULL)
public record PetDto(
        @Null
        Long id,
        @Size(max = 30)
        @NotBlank
        String name
) {
}
