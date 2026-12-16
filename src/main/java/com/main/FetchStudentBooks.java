
package com.main;

import java.util.List;

import com.Student;
import com.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchStudentBooks {

    public static void main(String[] args) {

        EntityManagerFactory fac =
                Persistence.createEntityManagerFactory("dev");

        EntityManager man = fac.createEntityManager();

        List<Student> students = man.createQuery(
                "SELECT s FROM Student s", Student.class)
                .getResultList();

        for (Student s : students) {

            System.out.println("Student: " + s.getName());
            System.out.println("Borrowed Books:");

            if (s.getBook() != null) {
                for (Book b : s.getBook()) {
                    System.out.println("- " + b.getTitle());
                }
            }

            System.out.println("----------------------");
        }

        man.close();
        fac.close();
    }
}
