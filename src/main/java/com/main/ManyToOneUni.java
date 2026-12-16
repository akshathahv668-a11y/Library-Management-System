package com.main;

import com.unidirectional.BookUni;
import com.unidirectional.CategoryUni;

import jakarta.persistence.*;

public class ManyToOneUni {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();

        CategoryUni category = new CategoryUni();
        category.setName("Programming");

        BookUni b1 = new BookUni();
        b1.setTitle("Java Basics");
        b1.setCategory(category);

        BookUni b2 = new BookUni();
        b2.setTitle("Advanced Java");
        b2.setCategory(category);

        manager.persist(category);
        manager.persist(b1);
        manager.persist(b2);

        transaction.commit();

        System.out.println("Unidirectional Many-to-One executed successfully!");

        manager.close();
        factory.close();
    }
}