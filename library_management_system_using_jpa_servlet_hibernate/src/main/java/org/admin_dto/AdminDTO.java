package org.admin_dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.admin_dao.AdminDAO;
@Entity
@Table(name="admin")
public class AdminDTO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int adminid;
	@Column(name = "adminname", nullable = false)
	private String adminname;
	@Column(name = "adminemailid", nullable = false, unique = true)
	private String adminemailid;
	@Column(name = "adminpassword", nullable = false, unique = true)
	private String adminpassword;
	@Column(name = "adminnumber", nullable = false, unique = true)
	private long adminphonenumber;

	public AdminDTO() {

	}

	public AdminDTO(String adminname, String adminemailid, String adminpassword, long adminphonenumber) {
		super();
		this.adminname = adminname;
		this.adminemailid = adminemailid;
		this.adminpassword = adminpassword;
		this.adminphonenumber = adminphonenumber;
	}

	public int getAminId() {
		return adminid;
	}

	public String getAdminname() {
		return adminname;
	}

	public void setAdminname(String adminname) {
		this.adminname = adminname;
	}

	public String getAdminemailid() {
		return adminemailid;
	}

	public void setAdminemailid(String adminemailid) {
		this.adminemailid = adminemailid;
	}

	public String getAdminpassword() {
		return adminpassword;
	}

	public void setAdminpassword(String adminpassword) {
		this.adminpassword = adminpassword;
	}

	public long getAdminphonenumber() {
		return adminphonenumber;
	}

	public void setAdminphonenumber(long adminphonenumber) {
		this.adminphonenumber = adminphonenumber;
	}

	@Override
	public String toString() {
		return "Admin [adminname=" + adminname + ", adminemailid=" + adminemailid + ", adminpassword=" + adminpassword
				+ ", adminphonenumber=" + adminphonenumber + "]";
	}
	
	
	

}
