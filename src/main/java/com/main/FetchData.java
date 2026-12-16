package com.main;

import java.util.List;

import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		List<Book> books = man.createQuery(
                "SELECT b FROM Book b", Book.class)
                .getResultList();

        for (Book b : books) {
            System.out.println("Book ID: " + b.getId());
            System.out.println("Title: " + b.getTitle());
            System.out.println("Author: " + b.getAuthor());
            System.out.println("----------------------");
        }

        man.close();
        fac.close();
	}

}
