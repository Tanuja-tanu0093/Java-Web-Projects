package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class SelectionOfUserDetailsByUsingAddress {

	public static void main(String[] args) {
		String selection_by_using_address = "select user from UserInformation user where user.address='jntu'";

		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");

		EntityManager entityManager = entityManagerFactory.createEntityManager();

		EntityTransaction entityTransaction = entityManager.getTransaction();

		entityTransaction.begin();

		Query query = entityManager.createQuery(selection_by_using_address);

		List<UserInformation> resultList = query.getResultList();

		for (UserInformation userInformation : resultList) {
			System.out.println("User Id:" + userInformation.getUserid());
			System.out.println("User Name:" + userInformation.getUsername());
			System.out.println("User Email Id:" + userInformation.getUseremailid());
			System.out.println("User Mobile Number:" + userInformation.getMobilenumber());
			System.out.println("User Address:" + userInformation.getAddress());
			System.out.println("User Gender:" + userInformation.getGender());
			System.out.println("User Password:" + userInformation.getPassword());
			System.out.println("---------------****************---------------------------");

		}

	}

}
