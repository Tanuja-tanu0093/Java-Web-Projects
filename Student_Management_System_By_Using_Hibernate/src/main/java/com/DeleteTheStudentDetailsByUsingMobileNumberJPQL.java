package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteTheStudentDetailsByUsingMobileNumberJPQL {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String delete_student_details_by_using_mobile_number = "delete StudentDetails student where student.studentmobilenumber=?1";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		Query query = entityManager.createQuery(delete_student_details_by_using_mobile_number);
		System.out.println("Enter Student Mobile Number");
		long studentMobileNumber = sc.nextLong();
		query.setParameter(1, studentMobileNumber);
		int numberOfRowsDeleted = query.executeUpdate();
		if (numberOfRowsDeleted > 0) {
			System.out.println("Student details deleted successfully!!");
			entityTransaction.commit();
		} else {
			System.out.println("No Student details found");
		}

	}

}
