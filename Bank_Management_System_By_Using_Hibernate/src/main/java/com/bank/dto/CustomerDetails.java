package com.bank.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class CustomerDetails {
	@Id
	private int customerid;
	private String customername;
	private long mobilenumber;
	private long aadharnumber;
	private String pannumber;
	private String emailid;
	private String address;
	private String designation;
	private long accountnumber;
	private int customerpin;
	private String ifsccode;
	private String branch;
	private String typeofaccount;
	private double amount;
	private String gender;

	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public int getCustomerid() {
		return customerid;
	}

	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}

	public long getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public long getAadharnumber() {
		return aadharnumber;
	}

	public void setAadharnumber(long aadharnumber) {
		this.aadharnumber = aadharnumber;
	}

	public String getPannumber() {
		return pannumber;
	}

	public void setPannumber(String pannumber) {
		this.pannumber = pannumber;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public long getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(long accountnumber) {
		this.accountnumber = accountnumber;
	}

	public int getCustomerpin() {
		return customerpin;
	}

	public void setCustomerpin(int customerpin) {
		this.customerpin = customerpin;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getTypeofaccount() {
		return typeofaccount;
	}

	public void setTypeofaccount(String typeofaccount) {
		this.typeofaccount = typeofaccount;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public CustomerDetails() {

	}

	public CustomerDetails(String customername, int customerid, long mobilenumber, long aadharnumber, String pannumber,
			String emailid, String address, String designation, long accountnumber, int customerpin, String ifsccode,
			String branch, String typeofaccount, double amount, String gender) {
		super();
		this.customername = customername;
		this.customerid = customerid;
		this.mobilenumber = mobilenumber;
		this.aadharnumber = aadharnumber;
		this.pannumber = pannumber;
		this.emailid = emailid;
		this.address = address;
		this.designation = designation;
		this.accountnumber = accountnumber;
		this.customerpin = customerpin;
		this.ifsccode = ifsccode;
		this.branch = branch;
		this.typeofaccount = typeofaccount;
		this.amount = amount;
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "CustomerDetails [customername=" + customername + ", customerid=" + customerid + ", mobilenumber="
				+ mobilenumber + ", aadharnumber=" + aadharnumber + ", pannumber=" + pannumber + ", emailid=" + emailid
				+ ", address=" + address + ", designation=" + designation + ", accountnumber=" + accountnumber
				+ ", customerpin=" + customerpin + ", ifsccode=" + ifsccode + ", branch=" + branch + ", typeofaccount="
				+ typeofaccount + ", amount=" + amount + ", gender=" + gender + "]";
	}

}
