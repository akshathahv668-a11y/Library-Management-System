
package com.main;

import java.util.List;

import com.Library;
import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchLibraryBooks {

    public static void main(String[] args) {

        EntityManagerFactory fac =
                Persistence.createEntityManagerFactory("dev");

        EntityManager man = fac.createEntityManager();

        List<Library> libraries = man.createQuery(
                "SELECT l FROM Library l", Library.class)
                .getResultList();

        for (Library l : libraries) {

            System.out.println("Library: " + l.getName());

            if (l.getBook() != null) {
                for (Book b : l.getBook()) {
                    System.out.println("Book: " + b.getTitle());
                }
            }

            System.out.println("----------------------");
        }

        man.close();
        fac.close();
    }
}
