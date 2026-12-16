package com.unidirectional;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class LibraryUni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToMany
    @JoinColumn(name = "library_id")
    private List<BookUni> books;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<BookUni> getBooks() {
        return books;
    }

    public void setBooks(List<BookUni> books) {
        this.books = books;
    }
}