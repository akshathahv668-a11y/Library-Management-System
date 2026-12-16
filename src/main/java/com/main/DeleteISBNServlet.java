
package com.main;

import java.io.IOException;
import com.ISBN;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteISBN")
public class DeleteISBNServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");
        EntityManager manager = factory.createEntityManager();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            manager.getTransaction().begin();

            ISBN isbn = manager.find(ISBN.class, id);

            if (isbn == null) {
                manager.getTransaction().rollback();
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "ISBN not found");
                return;
            }

            // Check whether this ISBN is assigned to a book
            Long count = manager.createQuery(
                    "SELECT COUNT(b) FROM Book b WHERE b.isbn.id = :id",
                    Long.class)
                    .setParameter("id", id)
                    .getSingleResult();

            if (count > 0) {
                manager.getTransaction().rollback();
                response.sendError(HttpServletResponse.SC_CONFLICT,
                        "Cannot delete ISBN because it is assigned to a book.");
                return;
            }

            manager.remove(isbn);
            manager.getTransaction().commit();

            response.sendRedirect(request.getContextPath() + "/isbns");

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            throw new ServletException("Unable to delete ISBN", e);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
