package com.kce.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.kce.bean.Payment;

public class CashierService {

	List<Payment> payments = new ArrayList<Payment>();
	public boolean addPayment(int studentId,String fineType,double amount,Date date,int cashierId) {
 	   Payment payment = new Payment();
 	   payment.setPaymentId(payments.size()+1);
 	   payment.setStudentId(studentId);
 	   payment.setFineType(fineType);
 	   payment.setAmount(amount);
 	   payment.setDate(date);
 	   payment.setCashierId(cashierId);
 	   payments.add(payment);
 	   return true;
    }
    public boolean updatePayment(int paymentId,int studentId,String fineType,double amount,Date date,int cashierId) { 
 	   for(Payment p : payments) {
 		   if(paymentId == p.getPaymentId()) {
 			   p.setStudentId(studentId);
 	    	   p.setFineType(fineType);
 	    	   p.setAmount(amount);
 	    	   p.setDate(date);
 	    	   p.setCashierId(cashierId);
 	    	   return true;
 		   }
 	   }
 	   return false;
    }
    
    public boolean deletePayment(int paymentId) {
 	   return payments.removeIf(p -> p.getPaymentId() == paymentId);
    }
}
