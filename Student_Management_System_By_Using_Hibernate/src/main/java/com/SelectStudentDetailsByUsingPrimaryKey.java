package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SelectStudentDetailsByUsingPrimaryKey {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		System.out.println("Enter student id");
		int studentId = sc.nextInt();
		StudentDetails studentDetails = entityManager.find(StudentDetails.class, studentId);
		if (studentDetails != null) {
			System.out.println(studentDetails);
		}

	}

}
