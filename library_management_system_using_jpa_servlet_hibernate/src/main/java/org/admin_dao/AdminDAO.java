package org.admin_dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.admin_dto.AdminDTO;

public class AdminDAO {

	
	public void insertAdminDetails(AdminDTO adminDTO)
	{
			
		// 1)Load the persistence.xml file
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("library_management_system_using_jpa_servlet_hibernate");
		// 2)Establishing the connection
		// 3)Create platform
		EntityManager em = emf.createEntityManager();
		// System.out.println(em);
		// System.out.println(em.getProperties());

		// 4)Begin the transaction

		EntityTransaction transaction = em.getTransaction();
		transaction.begin();
		// 5)Perform all the operations

		em.persist(adminDTO);

		// 6)Committing the transaction

		transaction.commit();

	}

}


