package com.kce.bean;

import java.util.Date;

public class Payment {

	private int paymentId ;
	private int studentId;
	private String fineType;
	private double amount ;
	private Date date ;
	private int cashierId;
	
	public int getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getFineType() {
		return fineType;
	}
	public void setFineType(String fineType) {
		this.fineType = fineType;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public int getCashierId() {
		return cashierId;
	}
	public void setCashierId(int cashierId) {
		this.cashierId = cashierId;
	}
	@Override 
	public String toString() { 
		return "Payment{" + "paymentId=" + paymentId + ", studentId=" + studentId + ", fineType='" + fineType + '\'' + ", amount=" + amount + ", date=" + date + ", cashierId=" + cashierId + '}'; }
}
