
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

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {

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

            Student student = manager.find(Student.class, id);

            if (student == null) {
                manager.getTransaction().rollback();
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student not found");
                return;
            }

            // Remove the student's book relationships first
            manager.createNativeQuery(
                "DELETE FROM student_book WHERE student_id = ?1")
                .setParameter(1, id)
                .executeUpdate();

            manager.remove(student);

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
