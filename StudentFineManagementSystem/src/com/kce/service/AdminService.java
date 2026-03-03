package com.kce.service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.kce.bean.Payment;

public class AdminService {

		List<Payment> payments = new ArrayList<Payment>();
		
		public List<Payment> viewAllPayment(){
			return payments;
		}
		
       public List<Payment> filterPaymentsByFinetype(String fineType){
    	   List<Payment> paymentsByFine = new ArrayList<Payment>();
    	   for(Payment p : payments) {
    		   if(p.getFineType().equals(fineType)) {
    			   paymentsByFine.add(p);
    		   }
    	   }
    	   return paymentsByFine;
       }
       
       public List<Payment> filterPaymentsByStudent(int studentId){
    	   List<Payment> paymentsByStudent = new ArrayList<Payment>();
    	   for(Payment p : payments) {
    		   if(p.getStudentId()== studentId) {
    			   paymentsByStudent.add(p);
    		   }
    	   }
    	   return paymentsByStudent;
       }
       
       public List<Payment> filterPaymentsByDate(Date date){
    	   List<Payment> paymentsByDate = new ArrayList<Payment>();
    	   for(Payment p : payments) {
    		   if(p.getDate().equals(date)) {
    			   paymentsByDate.add(p);
    		   }
    	   }
    	   return paymentsByDate;
       }
       
       public List<Payment> filterPaymentsByFineWithDate(String fineType,Date date){
    	   List<Payment> paymentsByFine = new ArrayList<Payment>();
    	   for(Payment p : payments) {
    		   if(p.getDate().equals(date) && p.getFineType().equals(fineType)) {
    			   paymentsByFine.add(p);
    		   }
    	   }
    	   return paymentsByFine;
       }
       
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
