package org.admin_dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class AdminDAO {

	public static void main(String[] args) {

		String insertAdminSignupDetails = "INSERT INTO admin(adminname,adminemailid,adminpassword,adminnumber)VALUES(?,?,?,?)";

		EntityManagerFactory entityManagerFactory = Persistence
				.createEntityManagerFactory("library_management_system_using_hibernate_jsp_servlets");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(insertAdminSignupDetails);
		entityTransaction.commit();
	}

}