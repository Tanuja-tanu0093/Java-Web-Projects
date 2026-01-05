package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

//For selection commit() is not mandatory
public class SelectAllUserDetailsByUsingJPQL {

	public static void main(String[] args) {

		String selection = "select user from UserInformation user";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");

		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		Query query = entityManager.createQuery(selection);
		System.out.println(query);
		List<UserInformation> resultList = query.getResultList();

		for (UserInformation userInformation : resultList) {
			System.out.println("User Information:");
			System.out.println("User Id:" + userInformation.getUserid());
			System.out.println("User Name:" + userInformation.getUsername());
			System.out.println("User Email id:" + userInformation.getUseremailid());
			System.out.println("User Mobile Number:" + userInformation.getMobilenumber());
			System.out.println("User Address:" + userInformation.getAddress());
			System.out.println("User Password:" + userInformation.getPassword());
			System.out.println(
					"----------**************------------------------**************--------------************");
		}

	}

}
