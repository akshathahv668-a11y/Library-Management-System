package com.unidirectional;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class StudentUni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToMany
    @JoinTable(
        name = "student_book_uni",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "book_id")
    )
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