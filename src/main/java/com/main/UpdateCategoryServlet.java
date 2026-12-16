
package com.main;

import java.io.IOException;

import com.Category;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateCategory")
public class UpdateCategoryServlet extends HttpServlet {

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

            Category category = manager.find(Category.class, id);

            if (category == null) {
                manager.getTransaction().rollback();
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Category not found");
                return;
            }

            category.setName(name);

            manager.getTransaction().commit();

            response.sendRedirect(
                request.getContextPath() + "/categories");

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
