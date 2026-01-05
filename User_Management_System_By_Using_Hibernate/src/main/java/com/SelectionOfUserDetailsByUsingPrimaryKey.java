package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SelectionOfUserDetailsByUsingPrimaryKey {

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

		if (userInformation != null) {
			System.out.println(userInformation);
			entityTransaction.commit();
		} else {
			System.out.println("No user found");
		}

	}

}
