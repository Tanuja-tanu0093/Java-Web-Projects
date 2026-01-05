package org.admin_controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.admin_dao.AdminDAO;
import org.admin_dto.AdminDTO;
import org.admin_service.AdminService;
@WebServlet("/admin-signup-servlet")
public class AdminSignupServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {


		String name = request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String number=request.getParameter("number");
		 
		
	AdminDTO admin=new AdminDTO();
	//Name validation
	 if(!AdminService.validationOfAdminName(name))
	 {
		 request.setAttribute("error","Invalid Name");
		 RequestDispatcher dispatcher=request.getRequestDispatcher("/admin/adminsignup.jsp");

		 dispatcher.forward(request, response);
		 return;//to stop further execution
	 }
	 admin.setAdminname(name);
	 //Email validation
	 
	 email=AdminService.validationOfAdminEmailId(email);
	 if(email==null)
	 {
		 
		request.setAttribute("error","Invalid Email");
		RequestDispatcher dispatcher=request.getRequestDispatcher("/admin/adminsignup.jsp");

		dispatcher.forward(request,response);
		return ;
	 }
	admin.setAdminemailid(email);
	//Password Validation
	if(!AdminService.validatingAdminPassword(password))
	{
		request.setAttribute("error","Invalid Password");
		RequestDispatcher dispatcher=request.getRequestDispatcher("/admin/adminsignup.jsp");

		dispatcher.forward(request, response);
		return;
	}
	
	admin.setAdminpassword(password);
	
	//Number Validation
	if(!AdminService.validationOfAdminNumber(number))
	{
		request.setAttribute("error","Invalid Phone Number");
		RequestDispatcher dispatcher=request.getRequestDispatcher("/admin/adminsignup.jsp");

		dispatcher.forward(request, response);
		return;
	}
		
	Long num=Long.parseLong(number);
	admin.setAdminphonenumber(num);
		

	//To call the insertAdminDetails() in the adminDAO layer
	AdminDAO adminDAO = new AdminDAO();
    adminDAO.insertAdminDetails(admin);

	
	response.sendRedirect("adminlogin.jsp");
	}
	
	
	
	

}
