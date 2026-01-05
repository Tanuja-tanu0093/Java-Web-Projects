package com.bank.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="Admin_Details")
public class AdminDetails {

	@Id
	@Column(name = "admin_id")
	private int adminid;
	@Column(name = "admin_email_id", nullable = false, unique = true)
	private String adminemailid;
	@Column(name = "admin_password", nullable = false, unique = true)
	private String adminpassword;

	public AdminDetails() {

	}

	public String getAdminemailid() {
		return adminemailid;
	}

	public void setAdminemailid(String adminemailid) {
		this.adminemailid = adminemailid;
	}

	public int getAdminid() {
		return adminid;
	}

	public void setAdminid(int adminid) {
		this.adminid = adminid;
	}

	public String getAdminpassword() {
		return adminpassword;
	}

	public void setAdminpassword(String adminpassword) {
		this.adminpassword = adminpassword;
	}

	public AdminDetails(String adminemailid, int adminid, String adminpassword) {
		super();
		this.adminemailid = adminemailid;
		this.adminid = adminid;
		this.adminpassword = adminpassword;
	}

	@Override
	public String toString() {
		return "AdminDetails [adminemailid=" + adminemailid + ", adminid=" + adminid + ", adminpassword="
				+ adminpassword + "]";
	}

}
