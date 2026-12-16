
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

@WebServlet("/updateISBN")
public class UpdateISBNServlet extends HttpServlet {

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
            String num = request.getParameter("num");

            manager.getTransaction().begin();

            ISBN isbn = manager.find(ISBN.class, id);

            if (isbn == null) {
                manager.getTransaction().rollback();
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "ISBN not found");
                return;
            }

            isbn.setNum(num);

            manager.getTransaction().commit();

            response.sendRedirect(request.getContextPath() + "/isbns");

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            throw new ServletException("Unable to update ISBN", e);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
