package org.jsp.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Student;

public class StudentController {

	public static void main(String[] args) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("Student_Management_System_Hibernate");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		transaction.begin();

		Student student = new Student();
		student.setId(100);
		student.setAddress("Hyderabad");
		student.setEmail("krishna@gmail.com");
		student.setName("Krishna");
		student.setPassword("krishna@123");
		manager.persist(student);
		transaction.commit();
	}

}
