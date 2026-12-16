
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

@WebServlet("/deleteCategory")
public class DeleteCategoryServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            manager.getTransaction().begin();

            Category category = manager.find(Category.class, id);

            if (category == null) {
                manager.getTransaction().rollback();
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Category not found");
                return;
            }

            Long bookCount = manager.createQuery(
                "SELECT COUNT(b) FROM Book b WHERE b.cat.id = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();

            if (bookCount > 0) {
                manager.getTransaction().rollback();
                response.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Cannot delete category because books are assigned to it.");
                return;
            }

            manager.remove(category);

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
