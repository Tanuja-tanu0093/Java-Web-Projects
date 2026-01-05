package com.bank.dto;

import java.sql.Date;
import java.sql.Time;

import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class TransactionDetails {
	@Id
	private int transactionid;
	private String transactiontype;
	private Date transactiondate;
	private Time transactiontime;
	private double amount;
	private double balance;
	private long accountnumber;
	
	
	public TransactionDetails()
	{
		
	}
	public int getTransactionid() {
		return transactionid;
	}
	
	
	public void setTransactionid(int transactionid) {
		this.transactionid = transactionid;
	}
	public String getTransactiontype() {
		return transactiontype;
	}
	public void setTransactiontype(String transactiontype) {
		this.transactiontype = transactiontype;
	}
	public Date getTransactiondate() {
		return transactiondate;
	}
	public void setTransactiondate(Date transactiondate) {
		this.transactiondate = transactiondate;
	}
	public Time getTransactiontime() {
		return transactiontime;
	}
	public void setTransactiontime(Time transactiontime) {
		this.transactiontime = transactiontime;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public long getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(long accountnumber) {
		this.accountnumber = accountnumber;
	}
	public TransactionDetails(int transactionid, String transactiontype, Date transactiondate, Time transactiontime,
			double amount, double balance, long accountnumber) {
		super();
		this.transactionid = transactionid;
		this.transactiontype = transactiontype;
		this.transactiondate = transactiondate;
		this.transactiontime = transactiontime;
		this.amount = amount;
		this.balance = balance;
		this.accountnumber = accountnumber;
	}
	@Override
	public String toString() {
		return "TransactionDetails [transactionid=" + transactionid + ", transactiontype=" + transactiontype
				+ ", transactiondate=" + transactiondate + ", transactiontime=" + transactiontime + ", amount=" + amount
				+ ", balance=" + balance + ", accountnumber=" + accountnumber + "]";
	}
	
	
	
	
	

	
	
}

