
package com.main;

import java.io.IOException;

import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editBook")
public class EditBookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Book book = manager.find(Book.class, id);

            if (book == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Book not found");
                return;
            }

            request.setAttribute("book", book);

            request.getRequestDispatcher("/edit-book.jsp")
                   .forward(request, response);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
