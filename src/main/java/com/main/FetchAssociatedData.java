
package com.main;

import java.util.List;

import com.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchAssociatedData {

    public static void main(String[] args) {

        EntityManagerFactory fac =
                Persistence.createEntityManagerFactory("dev");

        EntityManager man = fac.createEntityManager();

        List<Book> books = man.createQuery(
                "SELECT b FROM Book b", Book.class)
                .getResultList();

        for (Book b : books) {

            System.out.println("Book: " + b.getTitle());
            System.out.println("Author: " + b.getAuthor());

            if (b.getIsbn() != null) {
                System.out.println("ISBN: " + b.getIsbn().getNum());
            }

            if (b.getLib() != null) {
                System.out.println("Library: " + b.getLib().getName());
            }

            if (b.getCat() != null) {
                System.out.println("Category: " + b.getCat().getName());
            }

            System.out.println("-------------------------");
        }

        man.close();
        fac.close();
    }
}
