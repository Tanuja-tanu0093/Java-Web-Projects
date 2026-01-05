package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

//Write a hibernate program to display the details of the user by using mobile number and password and email id 
//Note :-------------mobile number,password,email id taken at the run time

public class DynamicValuedQueryJPQL {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String select_user_information_by_using_position_parameter = "select user from UserInformation user where user.useremailid=? 1  and user.mobilenumber=? 2 and user.password=? 3 ";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");

		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		Query query = entityManager.createQuery(select_user_information_by_using_position_parameter);
		System.out.println("Enter mobile number");
		long mobileNumber = sc.nextLong();
		System.out.println("Enter email id");
		String emailId = sc.next();
		System.out.println("Enter user password");
		String userPassword = sc.next();
		query.setParameter(1, emailId);
		query.setParameter(2, mobileNumber);
		query.setParameter(3, userPassword);

		try {
			UserInformation userInformation = (UserInformation) query.getSingleResult();

			System.out.println("User Id:" + userInformation.getUserid());
			System.out.println("User Name:" + userInformation.getUsername());
			System.out.println("User Email is:" + userInformation.getUseremailid());
			System.out.println("User Password:" + userInformation.getPassword());
			System.out.println("User Address:" + userInformation.getAddress());
			System.out.println("User Gender:" + userInformation.getGender());
			System.out.println("User Mobile Number:" + userInformation.getMobilenumber());

		} catch (NoResultException e) {
			System.out.println("No Data Found ");
		}
	}
}
