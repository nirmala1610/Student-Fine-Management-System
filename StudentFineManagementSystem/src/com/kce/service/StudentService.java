package com.kce.service;

import java.util.ArrayList;
import java.util.List;

import com.kce.bean.Student;
import com.kce.bean.Transaction;

public class StudentService {

	List<Student> students = new ArrayList<Student>();
	List<Transaction> transactions = new ArrayList<Transaction>();
	public Student viewProfile(int studentId) {
		for(Student s : students) {
			if(s.getStudentId()==studentId) {
				return s;
			}
		}
		return null;
	}
	
	public boolean editProfile(int studentId,String name,String department,int year,double  balance) {
		for(Student s : students) {
			if(s.getStudentId()==studentId) {
				s.setName(name);
				s.setDepartment(department);
				s.setYear(year);
				s.setBalance(balance); 
				return true;
			}
		}
		return false;
	}
	
	public List<Transaction> viewTransactions(int studentId) {
	    List<Transaction> studentTransactions = new ArrayList<>();
	    for (Transaction t : transactions) {
	        if (t.getStudentId() == studentId) {
	            studentTransactions.add(t);
	        }
	    }
	    return studentTransactions;
	}

	
	public double viewBalance(int studentId) {
		for(Student s : students) {
			if(s.getStudentId()==studentId) {
				return s.getBalance();
			}
		}
		return 0.0;
	}
}
