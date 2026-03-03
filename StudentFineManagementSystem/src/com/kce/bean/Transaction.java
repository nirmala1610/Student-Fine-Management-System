package com.kce.bean;

import java.util.Date;

public class Transaction {

	private int transactionId  ;
	private int studentId  ;
	private int paymentId ;
	private String status;
	private Date date;
	public int getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public int getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	@Override
	public String toString() {
	    return "Transaction{" +
	            "transactionId=" + transactionId +
	            ", studentId=" + studentId +
	            ", paymentId=" + paymentId +
	            ", status='" + status + '\'' +
	            ", date=" + date +
	            '}';
	}

}
