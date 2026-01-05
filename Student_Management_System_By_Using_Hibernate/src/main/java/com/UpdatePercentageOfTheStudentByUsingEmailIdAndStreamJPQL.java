package com;

/*
 * WAP TO UPDATE THE PERCENTAGE OF THE STUDENT BY USING EMAIL ID AND STREAM???
 */
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdatePercentageOfTheStudentByUsingEmailIdAndStreamJPQL {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String update_percentage_of_the_student_by_using_emailid_and_stream = "update StudentDetails student  set student.percentage=? 1 where student.studentemailid=?2 and student.degree=?3";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		Query query = entityManager.createQuery(update_percentage_of_the_student_by_using_emailid_and_stream);
		System.out.println("Enter Student Email id");
		String studentEmailId = sc.next();
		System.out.println("Enter student degree");
		String studentDegree = sc.next();
		System.out.println("Enter student percentage");
		double studentPercentage = sc.nextDouble();
		query.setParameter(1, studentPercentage);
		query.setParameter(2, studentEmailId);
		query.setParameter(3, studentDegree);
		int numberOfRowsUpdated = query.executeUpdate();

		if (numberOfRowsUpdated > 0) {

			System.out.println("Number of rows updated:" + numberOfRowsUpdated);
			System.out.println("Student details updated successfully");
			entityTransaction.commit();
		} else {
			System.out.println("No student details found");
		}

	}
}
