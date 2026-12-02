package com.learning.jpql.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController 
@RequestMapping ("/api/usuarios")
@Tag (name = "Usuario", description = "endpoint mapping for user interactions")
public class UsuarioController 
{
    
    @PostMapping
    @Operation (
        summary = "Registers a new user",
        description = "Registers a new user with the info provided by the user request"
    )
    @ApiResponses (value = {
        @ApiResponse (responseCode = "201", description = "User Registered sucessfully"),
        @ApiResponse (responseCode = "400", description = "The request provided is invalid"),
        @ApiResponse (responseCode = "409", description = "That user already exists"),
        @ApiResponse (responseCode = "422", description = "The user data informed isn't valid")
    })
    public ResponseEntity<String> registerUser()
    {
        return ResponseEntity.ok("what");
    } 

    @GetMapping
    @Operation (
        summary = "Lists all the users",
        description = "Lists all the users registered in the database"
    )
    @ApiResponses (value = {
        @ApiResponse (responseCode = "200", description = "Users were listed"),
        @ApiResponse (responseCode = "400", description = "The request provided is invalid")
    })
    public ResponseEntity<String> listUsers()
    {
        return ResponseEntity.ok("what");
    }

    @GetMapping("/{id}")
    @Operation (
        summary = "Finds a user by its ID",
        description = "Searches in the database for an user with the ID provided"
    )
    @ApiResponses (value = {
        @ApiResponse (responseCode = "200", description = "User was found and listed"),
        @ApiResponse (responseCode = "400", description = "The request provided is invalid"),
        @ApiResponse (responseCode = "404", description = "The user with the ID provided wasn't found"),
    })
    public ResponseEntity<String> findById(@PathVariable Long id)
    {
        return ResponseEntity.ok("what");
    }

    @PutMapping("/{id}")
    @Operation (
        summary = "Updates an user data",
        description = "Searches in the database for an user with the ID and updates its data"
    )
    @ApiResponses (value = {
        @ApiResponse (responseCode = "200", description = "User was found and updated"),
        @ApiResponse (responseCode = "400", description = "The request provided is invalid"),
        @ApiResponse (responseCode = "404", description = "The user with the ID provided wasn't found"),
        @ApiResponse (responseCode = "409", description = "The email provided was already taken"),
        @ApiResponse (responseCode = "422", description = "The user data informed isn't valid")
    })
    public ResponseEntity<String> updateUser(@PathVariable Long id)
    {
        return ResponseEntity.ok("what");
    }

    @DeleteMapping("/{id}")
    @Operation (
        summary = "Deletes an user by its ID",
        description = "Searches in the database for an user with the ID and deletes it"
    )
    @ApiResponses (value = {
        @ApiResponse (responseCode = "204", description = "The user was deleted"),
        @ApiResponse (responseCode = "404", description = "The user with the ID provided wasn't found"),
        @ApiResponse (responseCode = "409", description = "The user informed has dependencies")
    })
    public ResponseEntity<String> deleteUser(@PathVariable Long id)
    {
        return ResponseEntity.ok("what");
    }
}
