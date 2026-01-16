package com.app.librarymanagement.controller;


import com.app.librarymanagement.model.Author;
import com.app.librarymanagement.Service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
@Tag(name = "Author APIs", description = "APIs for managing authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @Operation(summary = "Add a new author")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Author added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid author data")
    })
    @PostMapping("/add")
    public Author addAuthor(
            @Parameter(description = "Author object to be added")
            @RequestBody Author author
    ) {
        return authorService.addAuthor(author);
    }

    @Operation(summary = "Get author by ID")
    @GetMapping("/{id}")
    public Author getAuthorById(
            @Parameter(description = "Author ID")
            @PathVariable int id
    ) {
        return authorService.getAuthorById(id);
    }

    @Operation(summary = "Get all authors")
    @GetMapping("/all")
    public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @Operation(summary = "Delete author by ID")
    @DeleteMapping("/{id}")
    public String deleteAuthor(
            @Parameter(description = "Author ID")
            @PathVariable int id
    ) {
        authorService.deleteAuthor(id);
        return "Author deleted successfully";
    }
}

