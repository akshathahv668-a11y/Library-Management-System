package com.main;

import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		Book b=man.find(Book.class, 4);
		if (b != null) {
            b.setTitle("Jugari Cross");
            b.setAuthor("Poornachandra Tejaswi.");
            System.out.println("Book updated successfully!");
        }
		else {
            System.out.println("Book not found!");
            tran.rollback();
        }
		tran.commit();
		man.close();
		fac.close();
	}

}
