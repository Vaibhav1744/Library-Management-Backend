package com.app.librarymanagement.Service.Implementation;

import com.app.librarymanagement.Repository.AuthorRepository;
import com.app.librarymanagement.Service.AuthorService;
import com.app.librarymanagement.model.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public Author addAuthor(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public Author getAuthorById(int id) {
        return authorRepository.findById(id).orElse(null);
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Override
    public void deleteAuthor(int id) {
        authorRepository.deleteById(id);
    }
}