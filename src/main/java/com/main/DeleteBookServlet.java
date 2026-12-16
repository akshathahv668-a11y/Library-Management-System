
package com.main;

import java.io.IOException;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteBook")
public class DeleteBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            int bookId = Integer.parseInt(
                    request.getParameter("bookId"));

            manager.getTransaction().begin();

            // Delete book relationships first
            manager.createNativeQuery(
                "DELETE FROM student_book WHERE book_id = ?1")
                .setParameter(1, bookId)
                .executeUpdate();

            // Delete the book record
            int rows = manager.createQuery(
                "DELETE FROM Book b WHERE b.id = :id")
                .setParameter("id", bookId)
                .executeUpdate();

            manager.getTransaction().commit();

            response.sendRedirect(
                request.getContextPath() + "/books");

        } catch (Exception e) {

            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }

            throw new ServletException(e);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
