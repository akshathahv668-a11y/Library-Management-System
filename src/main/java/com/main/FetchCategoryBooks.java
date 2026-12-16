
package com.main;

import java.util.List;

import com.Category;
import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchCategoryBooks {

    public static void main(String[] args) {

        EntityManagerFactory fac =
                Persistence.createEntityManagerFactory("dev");

        EntityManager man = fac.createEntityManager();

        List<Category> categories = man.createQuery(
                "SELECT c FROM Category c", Category.class)
                .getResultList();

        for (Category c : categories) {

            System.out.println("Category: " + c.getName());

            if (c.getBook() != null) {
                for (Book b : c.getBook()) {
                    System.out.println("Book: " + b.getTitle());
                }
            }

            System.out.println("----------------------");
        }

        man.close();
        fac.close();
    }
}
