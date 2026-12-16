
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

@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            List<Book> books = manager.createQuery(
                    "SELECT b FROM Book b", Book.class)
                    .getResultList();

            request.setAttribute("books", books);
            
            long totalBooks = manager.createQuery(
                    "SELECT COUNT(b) FROM Book b", Long.class)
                    .getSingleResult();

            request.setAttribute("totalBooks", totalBooks);

            String path = request.getServletPath();

            if (path.equals("/dashboard")) {
                request.getRequestDispatcher("/index.jsp")
                       .forward(request, response);
            } else {
                request.getRequestDispatcher("/books.jsp")
                       .forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException("Unable to retrieve books", e);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
