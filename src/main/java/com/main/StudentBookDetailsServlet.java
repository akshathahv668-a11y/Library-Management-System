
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

@WebServlet("/studentBookDetails")
public class StudentBookDetailsServlet extends HttpServlet {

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
                "SELECT DISTINCT s FROM Student s " +
                "LEFT JOIN FETCH s.book b " +
                "LEFT JOIN FETCH b.isbn " +
                "LEFT JOIN FETCH b.lib " +
                "LEFT JOIN FETCH b.cat",
                Student.class
            ).getResultList();

            request.setAttribute("students", students);

            request.getRequestDispatcher("/student-book-details.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                "Unable to retrieve student book details", e);
        } finally {
            manager.close();
            factory.close();
        }
    }
}
