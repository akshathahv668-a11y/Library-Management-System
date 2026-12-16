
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

@WebServlet("/addISBN")
public class AddISBNServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String num = request.getParameter("num");

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            ISBN isbn = new ISBN();
            isbn.setNum(num);

            manager.getTransaction().begin();
            manager.persist(isbn);
            manager.getTransaction().commit();

            response.sendRedirect(
                    request.getContextPath() + "/isbns");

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
