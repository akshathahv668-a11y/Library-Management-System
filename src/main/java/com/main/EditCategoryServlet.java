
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

@WebServlet("/editCategory")
public class EditCategoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Category category = manager.find(Category.class, id);

            if (category == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Category not found");
                return;
            }

            request.setAttribute("category", category);

            request.getRequestDispatcher("/edit-category.jsp")
                   .forward(request, response);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
