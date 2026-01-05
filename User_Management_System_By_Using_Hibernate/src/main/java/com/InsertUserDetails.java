package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertUserDetails {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter User Id");
		int userId = sc.nextInt();
		System.out.println("Enter User Name");
		String userName = sc.next();
		System.out.println("Enter User Email Id");
		String userEmailId = sc.next();
		System.out.println("Enter user password");
		String userPassword = sc.next();
		System.out.println("Enter User Mobile Number");
		long userMobileNumber = sc.nextLong();
		System.out.println("Enter User Gender");
		String userGender = sc.next();
		System.out.println("Enter User Address");
		String userAddress = sc.next();
//		System.out.println("Enter user Date Of Birth");
//		String userDOB=sc.next();

		UserInformation userInformation = new UserInformation(userId, userName, userEmailId, userPassword,
				userMobileNumber, userGender, userAddress);
		// 1)Load the persistence.xml file
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");
		// 2)Establishing the connection
		// 3)Create platform
		EntityManager em = emf.createEntityManager();
		// System.out.println(em);
		// System.out.println(em.getProperties());

		// 4)Begin the transaction

		EntityTransaction transaction = em.getTransaction();
		transaction.begin();
		// 5)Perform all the operations

		em.persist(userInformation);

		// 6)Committing the transaction

		transaction.commit();

	}

}
