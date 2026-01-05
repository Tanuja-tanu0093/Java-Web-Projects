package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdateMobileNumberWithoutUsingPrimaryKeyByUsingEmailId {

	public static void main(String[] args) {
		String update = "update UserInformation user set user.mobilenumber=7689043215  where user.useremailid='satya@gmail.com'";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin(); 
		Query query = entityManager.createQuery(update);
		System.out.println(query);
		int numberOfRows = query.executeUpdate();
		if (numberOfRows > 0) {
			System.out.println("Mobile number is updated successfully by using email id ");
			System.out.println("Number of rows effected:" + numberOfRows);
		} else {
			System.out.println("No data updated");
			System.out.println("Number of rows effected:" + numberOfRows);
		}
		entityTransaction.commit();
	}

}
