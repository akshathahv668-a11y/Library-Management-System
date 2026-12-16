package com.main;

import com.unidirectional.BookUni;
import com.unidirectional.ISBNUni;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneUni {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();

        ISBNUni isbn = new ISBNUni();
        isbn.setNumber("ISBN101");

        BookUni book = new BookUni();
        book.setTitle("Java Programming");
        book.setIsbn(isbn);

        manager.persist(isbn);
        manager.persist(book);

        transaction.commit();

        System.out.println("Unidirectional One-to-One executed successfully!");

        manager.close();
        factory.close();
    }
}