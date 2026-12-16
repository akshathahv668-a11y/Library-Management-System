
package com.main;

import java.io.IOException;
import java.util.List;

import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            Long totalBooks = manager.createQuery(
                    "SELECT COUNT(b) FROM Book b", Long.class)
                    .getSingleResult();

            Long totalStudents = manager.createQuery(
                    "SELECT COUNT(s) FROM Student s", Long.class)
                    .getSingleResult();

            Long totalLibraries = manager.createQuery(
                    "SELECT COUNT(l) FROM Library l", Long.class)
                    .getSingleResult();

            Long totalCategories = manager.createQuery(
                    "SELECT COUNT(c) FROM Category c", Long.class)
                    .getSingleResult();

            List<Book> recentBooks = manager.createQuery(
                    "SELECT b FROM Book b ORDER BY b.id DESC",
                    Book.class)
                    .setMaxResults(5)
                    .getResultList();

            request.setAttribute("totalBooks", totalBooks);
            request.setAttribute("totalStudents", totalStudents);
            request.setAttribute("totalLibraries", totalLibraries);
            request.setAttribute("totalCategories", totalCategories);
            request.setAttribute("recentBooks", recentBooks);

            request.getRequestDispatcher("/index.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to load dashboard", e);
        } finally {
            manager.close();
            factory.close();
        }
    }
}
