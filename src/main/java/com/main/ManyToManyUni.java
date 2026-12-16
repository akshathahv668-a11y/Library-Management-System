package com.main;

import java.util.ArrayList;
import java.util.List;

import com.unidirectional.BookUni;
import com.unidirectional.StudentUni;

import jakarta.persistence.*;

public class ManyToManyUni {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();

        BookUni b1 = new BookUni();
        b1.setTitle("Spring Boot");

        BookUni b2 = new BookUni();
        b2.setTitle("Hibernate");

        StudentUni s1 = new StudentUni();
        s1.setName("Akshatha");

        StudentUni s2 = new StudentUni();
        s2.setName("Chandana");

        s1.setBooks(new ArrayList<>(List.of(b1, b2)));
        s2.setBooks(new ArrayList<>(List.of(b1)));

        manager.persist(b1);
        manager.persist(b2);
        manager.persist(s1);
        manager.persist(s2);

        transaction.commit();

        System.out.println("Unidirectional Many-to-Many executed successfully!");

        manager.close();
        factory.close();
    }
}