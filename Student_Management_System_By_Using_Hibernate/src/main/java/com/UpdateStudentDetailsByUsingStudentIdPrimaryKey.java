package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateStudentDetailsByUsingStudentIdPrimaryKey {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		System.out.println("Enter student Id");
		int studentId = sc.nextInt();
		StudentDetails studentDetails = entityManager.find(StudentDetails.class, studentId);
		if (studentDetails != null) {
			System.out.println("Before Updation Student Details are:" + studentDetails);
			System.out.println("Updation of student mobile number based on student id");
			System.out.println("Enter student mobile number");
			long studentMobileNumber = sc.nextLong();

			studentDetails.setStudentmobilenumber(studentMobileNumber);

			entityManager.merge(studentDetails);
			entityTransaction.commit();
			System.out.println("Student mobile number is updated successfully!!!!");

		}

	}

}
