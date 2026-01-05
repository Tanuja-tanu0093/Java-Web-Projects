package com.bank.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Customer_Details")
public class CustomerDetails {
	@Id
	@Column(name = "customer_id")
	private int customerid;
	@Column(name = "customer_name", nullable = false)
	private String customername;
	@Column(name = "customer_mobile_number", nullable = false, unique = true)
	private long mobilenumber;
	@Column(name = "customer_aadhar_number", nullable = false, unique = true)
	private long aadharnumber;
	@Column(name = "customer_pan_number", nullable = false, unique = true)
	private String pannumber;
	@Column(name = "customer_email_id", nullable = false, unique = true)
	private String emailid;
	@Column(name = "customer_address", nullable = false)
	private String address;
	@Column(name = "customer_designation", nullable = false)
	private String designation;
	@Column(name = "customer_account_number", nullable = false, unique = true)
	private long accountnumber;
	@Column(name="customer_pin",nullable=false,unique=true)
	private int customerpin;
	@Column(name="customer_ifsc_code",nullable=false,unique=true)
	private String ifsccode;
	@Column(name="customer_branch",nullable=false)
	private String branch;
	@Column(name="customer_type_of_account",nullable=false)
	private String typeofaccount;
	@Column(name="customer_amount",nullable=false)
	private double amount;
	@Column(name="customer_gender",nullable=false)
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
