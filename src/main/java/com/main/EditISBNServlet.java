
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

@WebServlet("/editISBN")
public class EditISBNServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");
        EntityManager manager = factory.createEntityManager();

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            ISBN isbn = manager.find(ISBN.class, id);

            if (isbn == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "ISBN not found");
                return;
            }

            request.setAttribute("isbn", isbn);
            request.getRequestDispatcher("/edit-isbn.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to load ISBN", e);
        } finally {
            manager.close();
            factory.close();
        }
    }
}
