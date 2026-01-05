package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class SelectStudentDetailsWhereStudentPercentageIsLessThanTheGivenPercentage {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String select_student_details_where_student_percentage_is_less_than_given_percentage = "select student from  StudentDetails student  where student.percentage<?1";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		Query query = entityManager
				.createQuery(select_student_details_where_student_percentage_is_less_than_given_percentage);
		System.out.println("Enter student percentage");
		double studentPercantage = sc.nextDouble();
		query.setParameter(1, studentPercantage);
		List<StudentDetails> studentDetails = query.getResultList();
		if (studentDetails != null) {
			for (StudentDetails student : studentDetails) {
				System.out.println("Student Name:" + student.getStudentname());
				System.out.println("Student Id:" + student.getStudentid());
				System.out.println("Student Mobile Number:" + student.getStudentmobilenumber());
				System.out.println("Student Emial Id:" + student.getStudentemailid());
				System.out.println("Student Password:" + student.getPassword());
				System.out.println("Student Addresss:" + student.getAddress());
				System.out.println("Student Age:" + student.getAge());
				System.out.println("Student Degree:" + student.getDegree());
				System.out.println("Student Year of passout:" + student.getYearofpassout());
				System.out.println(
						"------------*******---------------*************------------------***************---------------");
			}
		} else {
			System.out.println("No student Details found");

		}

	}
}
