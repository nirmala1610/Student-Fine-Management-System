package com.kce.bean;

public class Student {

	private int studentId;
	private String name;
	private String department;
	private int year;
	private double  balance;
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
	    return "Student{" +
	            "studentId=" + studentId +
	            ", name='" + name + '\'' +
	            ", department='" + department + '\'' +
	            ", year=" + year +
	            ", balance=" + balance +
	            '}';
	}

}
