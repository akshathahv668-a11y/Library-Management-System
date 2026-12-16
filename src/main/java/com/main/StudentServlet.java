
package com.main;

import java.io.IOException;
import java.util.List;

import com.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            List<Student> students = manager.createQuery(
                    "SELECT s FROM Student s", Student.class)
                    .getResultList();

            request.setAttribute("students", students);

            request.getRequestDispatcher("/students.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to retrieve students", e);
        } finally {
            manager.close();
            factory.close();
        }
    }
}
