package com.learning.jpql.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(

    @NotBlank
    @Size (max = 120, message = "The name is too long")
    @Schema (description = "The users username", example = "John")
    String nome,

    @NotBlank
    @Size (max = 150, message = "The email provided is too long")
    @Email
    @Schema (description = "The users email", example = "john@example.com")
    String email,

    @NotBlank
    @Size (min = 8, max = 255, message = "The password has to be at least 8 characters long")
    @Pattern (
        regexp = ".*[^a-zA-Z0-9\\s].*",
        message = "The password has to contain at least one special character"
    )
    @Schema (description = "The users password", example = "john@123")
    String senha

) 
{

}
