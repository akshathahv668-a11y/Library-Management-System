
package com.main;

import java.io.IOException;

import com.Book;
import com.ISBN;
import com.Library;
import com.Category;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager manager = factory.createEntityManager();

        try {
            String title = request.getParameter("title");
            String author = request.getParameter("author");

            int isbnId = Integer.parseInt(request.getParameter("isbnId"));
            int libraryId = Integer.parseInt(request.getParameter("libraryId"));
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));

            ISBN isbn = manager.find(ISBN.class, isbnId);
            Library library = manager.find(Library.class, libraryId);
            Category category = manager.find(Category.class, categoryId);

            if (isbn == null || library == null || category == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid ISBN, Library or Category ID.");
                return;
            }

            Book book = new Book();
            book.setTitle(title);
            book.setAuthor(author);
            book.setIsbn(isbn);
            book.setLib(library);
            book.setCat(category);

            manager.getTransaction().begin();
            manager.persist(book);
            manager.getTransaction().commit();

            response.sendRedirect("books");

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            throw new ServletException("Unable to add book", e);

        } finally {
            manager.close();
            factory.close();
        }
    }
}
