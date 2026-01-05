package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteUserDetailsByUsingId {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter user id");
		int userId = sc.nextInt();
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		UserInformation userInformation = entityManager.find(UserInformation.class, userId);
		if (userInformation != null) {
			System.out.println("Before Deletion:" + userInformation);
			entityManager.remove(userInformation);
			System.out.println("After Deletion:" + userInformation);
			System.out.println("user details deleted successfully!!!");
			entityTransaction.commit();

		}

	}

}
