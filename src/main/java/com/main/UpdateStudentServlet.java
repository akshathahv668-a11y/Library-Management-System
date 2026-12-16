
package com.main;

import java.io.IOException;

import com.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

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

            Student student = manager.find(Student.class, id);

            if (student == null) {
                manager.getTransaction().rollback();
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student not found");
                return;
            }

            student.setName(name);

            manager.getTransaction().commit();

            response.sendRedirect(
                request.getContextPath() + "/students");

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
