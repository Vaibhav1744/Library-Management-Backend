package com.app.librarymanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "author")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int AuthId;

    private String AuthorName;
    private String AuthorAge;


    @Email
    @Column(unique = true)
    private String email;
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Book> books = new ArrayList<>();
    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public String getAuthorName() {
        return AuthorName;
    }

    public void setAuthorName(String authorName) {
        AuthorName = authorName;
    }

    public String getAuthorAge() {
        return AuthorAge;
    }

    public void setAuthorAge(String authorAge) {
        AuthorAge = authorAge;
    }

    public int getAuthId() {
        return AuthId;
    }

    public void setAuthId(int authId) {
        AuthId = authId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
