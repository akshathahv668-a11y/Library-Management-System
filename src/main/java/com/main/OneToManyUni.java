package com.main;

import java.util.ArrayList;
import java.util.List;

import com.unidirectional.BookUni;
import com.unidirectional.LibraryUni;

import jakarta.persistence.*;

public class OneToManyUni {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();

        BookUni b1 = new BookUni();
        b1.setTitle("Python Programming");

        BookUni b2 = new BookUni();
        b2.setTitle("Java Programming");

        LibraryUni library = new LibraryUni();
        library.setName("Central Library");

        List<BookUni> books = new ArrayList<>();
        books.add(b1);
        books.add(b2);

        library.setBooks(books);

        manager.persist(b1);
        manager.persist(b2);
        manager.persist(library);

        transaction.commit();

        System.out.println("Unidirectional One-to-Many executed successfully!");

        manager.close();
        factory.close();
    }
}