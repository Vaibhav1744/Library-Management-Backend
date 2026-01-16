package com.app.librarymanagement.Service;

import com.app.librarymanagement.model.Author;

import java.util.List;

public interface AuthorService {
    Author addAuthor(Author author);

    Author getAuthorById(int id);

    List<Author> getAllAuthors();

    void deleteAuthor(int id);
}
