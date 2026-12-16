package com.main;

import java.util.ArrayList;
import java.util.List;

import com.Book;
import com.Category;
import com.ISBN;
import com.Library;
import com.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		Book b=new Book();
		b.setTitle("400 Days");
		b.setAuthor("Chetan Bhagat");
		
		Book b1=new Book();
		b1.setTitle("Wings of Fire");
		b1.setAuthor("APJ Abdul kalam");
		
		Book b2=new Book();
		b2.setTitle("Atomic Habits");
		b2.setAuthor("James Clear");

		
		
		
		
		ISBN i=new ISBN();
		i.setNum("A1");
		
		ISBN i1=new ISBN();
		i1.setNum("A2");
		
		ISBN i2=new ISBN();
		i2.setNum("A3");
		
		b.setIsbn(i);
		b1.setIsbn(i1);
		b2.setIsbn(i2);
		i.setBook(b);
		i1.setBook(b1);
		i2.setBook(b2);
		
		
		
		
		Library l=new Library();
		l.setName("Central library");
		
		Library l1=new Library();
		l1.setName("City Library");
		
		Library l2=new Library();
		l2.setName("local Library");
		
		b.setLib(l);
		b1.setLib(l1);
		b2.setLib(l2);
		l.setBook(List.of(b));
		l1.setBook(List.of(b1));
		l2.setBook(List.of(b2));
		
		
		
		
		Category c=new Category();
		c.setName("Horror");
		
		Category c1=new Category();
		c1.setName("Autobiography");
		
		Category c2=new Category();
		c2.setName("personal development");
		
		b.setCat(c);
		b1.setCat(c1);
		b2.setCat(c2);
		
		c.setBook(List.of(b));
		c1.setBook(List.of(b1));
		c2.setBook(List.of(b2));
		
		
		
		
		
		Student s=new Student();
		s.setName("Akshatha");
		
		Student s1=new Student();
		s1.setName("Chandana");
		
		Student s2=new Student();
		s2.setName("Vishnu");
		
		s.setBook(new ArrayList<>(List.of(b, b1)));
		s1.setBook(new ArrayList<>(List.of(b1, b2)));
		s2.setBook(new ArrayList<>(List.of(b)));
		
		
		
		man.persist(b);
		man.persist(b1);
		man.persist(b2);
		
		man.persist(i);
		man.persist(i1);
		man.persist(i2);
		
		man.persist(c);
		man.persist(c1);
		man.persist(c2);
		
		man.persist(l);
		man.persist(l1);
		man.persist(l2);
		
		man.persist(s);
		man.persist(s1);
		man.persist(s2);
		
		tran.commit();
		
		System.out.println("All records inserted successfully!");
		
		man.close();
		fac.close();
		
	}

}
