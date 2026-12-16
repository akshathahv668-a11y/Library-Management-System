
package com.main;

import java.io.IOException;
import java.util.List;

import com.Library;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/libraries")
public class LibraryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            List<Library> libraries = manager.createQuery(
                    "SELECT l FROM Library l", Library.class)
                    .getResultList();

            request.setAttribute("libraries", libraries);

            request.getRequestDispatcher("/libraries.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to retrieve libraries", e);
        } finally {
            manager.close();
            factory.close();
        }
    }
}
