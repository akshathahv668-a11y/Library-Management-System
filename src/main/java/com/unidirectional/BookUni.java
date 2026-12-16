package com.unidirectional;

import jakarta.persistence.*;

@Entity
public class BookUni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    @OneToOne
    @JoinColumn(name = "isbn_id")
    private ISBNUni isbn;
    
    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryUni category;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ISBNUni getIsbn() {
        return isbn;
    }

    public void setIsbn(ISBNUni isbn) {
        this.isbn = isbn;
    }

	public CategoryUni getCategory() {
		return category;
	}

	public void setCategory(CategoryUni category) {
		this.category = category;
	}
    
}