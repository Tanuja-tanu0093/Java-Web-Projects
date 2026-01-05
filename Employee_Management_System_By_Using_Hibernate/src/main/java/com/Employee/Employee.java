package com.Employee;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {
     
	@Id
	private int employeeid;
	private String employeename;
	private String employeeemailid;
	private String employeeaddress;

	public Employee() {

	}

	public Employee(int employeeid, String employeename, String employeeemailid, String employeeaddress) {
		super();
		this.employeeid = employeeid;
		this.employeename = employeename;
		this.employeeemailid = employeeemailid;
		this.employeeaddress = employeeaddress;
	}

	public int getEmployeeid() {
		return employeeid;
	}

	public void setEmployeeid(int employeeid) {
		this.employeeid = employeeid;
	}

	public String getEmployeename() {
		return employeename;
	}

	public void setEmployeename(String employeename) {
		this.employeename = employeename;
	}

	public String getEmployeeemailid() {
		return employeeemailid;
	}

	public void setEmployeeemailid(String employeeemailid) {
		this.employeeemailid = employeeemailid;
	}

	public String getEmployeeaddress() {
		return employeeaddress;
	}

	public void setEmployeeaddress(String employeeaddress) {
		this.employeeaddress = employeeaddress;
	}

	@Override
	public String toString() {
		return "Employee [employeeid=" + employeeid + ", employeename=" + employeename + ", employeeemailid="
				+ employeeemailid + ", employeeaddress=" + employeeaddress + "]";
	}

}
