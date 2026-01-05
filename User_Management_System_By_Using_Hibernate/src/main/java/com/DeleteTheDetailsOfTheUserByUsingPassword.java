package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteTheDetailsOfTheUserByUsingPassword {

	public static void main(String[] args) {

		String delete = "delete from UserInformation user where  user.password=4321";
		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("User_Management_System_By_Using_Hibernate");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		Query query = entityManager.createQuery(delete);
		System.out.println(query);
		int numberOfRows = query.executeUpdate();
		if (numberOfRows > 0) {
			System.out.println("User Information deleted successfully!!!");
			System.out.println("Number of rows deleted:" + numberOfRows);
		} else {
			System.out.println("No data is deleted");
			System.out.println("Number of rows deleted:" + numberOfRows);
		}
		entityTransaction.commit();
	}

}
