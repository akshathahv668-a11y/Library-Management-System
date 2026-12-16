
package com.main;

import java.io.IOException;

import com.Library;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateLibrary")
public class UpdateLibraryServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");

            manager.getTransaction().begin();

            Library library = manager.find(Library.class, id);

            if (library == null) {
                manager.getTransaction().rollback();
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Library not found");
                return;
            }

            library.setName(name);

            manager.getTransaction().commit();

            response.sendRedirect(
                request.getContextPath() + "/libraries");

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
