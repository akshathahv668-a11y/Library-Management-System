
package com.main;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeleteData {

    public static void main(String[] args) {

        EntityManagerFactory fac =
                Persistence.createEntityManagerFactory("dev");

        EntityManager man = fac.createEntityManager();

        EntityTransaction tran = man.getTransaction();

        try {
            tran.begin();

            int bookId = 4;

           
            man.createNativeQuery(
                "DELETE FROM student_book WHERE book_id = ?1")
                .setParameter(1, bookId)
                .executeUpdate();

        
            int rows = man.createQuery(
                "DELETE FROM Book b WHERE b.id = :id")
                .setParameter("id", bookId)
                .executeUpdate();

            tran.commit();

            if (rows > 0) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (Exception e) {
            if (tran.isActive()) {
                tran.rollback();
            }
            e.printStackTrace();
        } finally {
            man.close();
            fac.close();
        }
    }
}
