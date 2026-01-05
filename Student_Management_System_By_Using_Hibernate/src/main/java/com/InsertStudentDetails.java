package com;

import java.sql.Date;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertStudentDetails {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student id");
		int student_id = sc.nextInt();
		System.out.println("Enter student name");
		String student_name = sc.next();
		System.out.println(" Enter Student email id");
		String student_email_id = sc.next();
		System.out.println("Enter student mobile number ");
		long student_mobile_number = sc.nextLong();
		System.out.println("Enter student age");
		int student_age = sc.nextInt();
		System.out.println("Enter student gender");
		String student_gender = sc.next();
		System.out.println("Enter student year of passout");
		int year_of_passout = sc.nextInt();
		System.out.println("Enter student date of birth");
		String student_DOB = sc.next();
		System.out.println("Enter student percentage");
		double student_percentage = sc.nextDouble();
		System.out.println("Enter student address");
		String student_address = sc.next();
		System.out.println("Enter student degree");
		String student_degree = sc.next();
		System.out.println("Enter student password");
		String student_password = sc.next();

		StudentDetails studentDetails = new StudentDetails(student_id, student_name, student_email_id,
				student_mobile_number, student_age, student_gender, year_of_passout, Date.valueOf(student_DOB),
				student_percentage, student_address, student_degree, student_password);

		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(studentDetails);
		entityTransaction.commit();

	}
}
