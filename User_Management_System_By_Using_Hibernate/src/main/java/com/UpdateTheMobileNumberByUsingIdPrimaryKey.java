package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateTheMobileNumberByUsingIdPrimaryKey {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");

		EntityManager entityManager = entityManagerFactory.createEntityManager();

		EntityTransaction entityTransaction = entityManager.getTransaction();

		entityTransaction.begin();

		System.out.println("Enter user id");
		int userId = sc.nextInt();
		UserInformation userInformation = entityManager.find(UserInformation.class, userId);
		System.out.println("Before updating the user information");
		System.out.println(userInformation);
		if (userInformation != null) {
			System.out.println("Enter mobile number to update");
			long mobileNumber = sc.nextLong();
			userInformation.setMobilenumber(mobileNumber);
			System.out.println("After updating user information");
			entityManager.merge(userInformation);
			entityTransaction.commit();
			System.out.println("Mobile Number is updated successfully");
		} else {
			System.out.println("No Data Found");
		}

	}

}
