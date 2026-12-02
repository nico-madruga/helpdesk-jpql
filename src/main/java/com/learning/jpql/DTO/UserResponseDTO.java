package com.learning.jpql.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

public record UserResponseDTO(

    @Schema (description = "The users ID", example = "1")
    Long id,

    @Schema (description = "The users username", example = "John")
    String nome,

    @Schema (description = "The users email", example = "john@example.com")
    String email
) 
{

}
