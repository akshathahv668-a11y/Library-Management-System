
package com.main;

import java.io.IOException;
import java.util.List;

import com.ISBN;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/isbns")
public class ISBNServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            List<ISBN> isbns = manager.createQuery(
                    "SELECT i FROM ISBN i", ISBN.class)
                    .getResultList();

            request.setAttribute("isbns", isbns);

            request.getRequestDispatcher("/isbn.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to retrieve ISBN details", e);
        } finally {
            manager.close();
            factory.close();
        }
    }
}
