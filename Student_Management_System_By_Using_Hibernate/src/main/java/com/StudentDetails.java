package com;

//  in entity class variable should be in  lower case only
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

//Hibernate core ----dependency
//javax.persistance
//hibernate core 5.5.0 final  dependency
@Entity
@Table(name = "Student_Details")
public class StudentDetails {

	@Id // primary key
	@Column(name = "Student_Id")
	private int studentid;
	@Column(name = "Student_Name", nullable = false)
	private String studentname;
	@Column(name = "Student_Email_Id", nullable = false, unique = true)
	private String studentemailid;
	@Column(name = "Student_Mobile_Number", nullable = false, unique = true)
	private long studentmobilenumber;
	@Column(name = "Student_Age", nullable = false)
	private int age;
	@Column(name = "Student_Gender", nullable = false)
	private String gender;
	@Column(name = "Student_Year_Of_Passout", nullable = false)
	private int yearofpassout;
	@Column(name = "Student_Date_Of_Birth", nullable = false)
	private Date dateofbirth;
	@Column(name = "Student_Percentage", nullable = false)
	private double percentage;
	@Column(name = "Student_Address", nullable = false)
	private String address;
	@Column(name = "Student_Degree", nullable = false)
	private String degree;
	@Column(name = "Student_Password", nullable = false, unique = true)
	private String password;

	public StudentDetails(int studentid, String studentname, String studentemailid, long studentmobilenumber, int age,
			String gender, int year_of_passout, Date student_DOB, double percentage, String address, String degree,
			String password) {
		super();
		this.studentid = studentid;
		this.studentname = studentname;
		this.studentemailid = studentemailid;
		this.studentmobilenumber = studentmobilenumber;
		this.age = age;
		this.gender = gender;
		this.yearofpassout = year_of_passout;
		this.dateofbirth = student_DOB;
		this.percentage = percentage;
		this.address = address;
		this.degree = degree;
		this.password = password;
	}

	public StudentDetails() {

		System.out.println("ORM  called the constructor to create it as a table");

	}

	public int getStudentid() {
		return studentid;
	}

	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public String getStudentemailid() {
		return studentemailid;
	}

	public void setStudentemailid(String studentemailid) {
		this.studentemailid = studentemailid;
	}

	public long getStudentmobilenumber() {
		return studentmobilenumber;
	}

	public void setStudentmobilenumber(long studentmobilenumber) {
		this.studentmobilenumber = studentmobilenumber;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getYearofpassout() {
		return yearofpassout;
	}

	public void setYearofpassout(int yearofpassout) {
		this.yearofpassout = yearofpassout;
	}

	public Date getDateofbirth() {
		return dateofbirth;
	}

	public void setDateofbirth(Date dateofbirth) {
		this.dateofbirth = dateofbirth;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Student_Details [studentid=" + studentid + ", studentname=" + studentname + ", studentemailid="
				+ studentemailid + ", studentmobilenumber=" + studentmobilenumber + ", age=" + age + ", gender="
				+ gender + ", yearofpassout=" + yearofpassout + ", dateofbirth=" + dateofbirth + ", percentage="
				+ percentage + ", address=" + address + ", degree=" + degree + ", password=" + password + "]";
	}

}
