package com.kce.main;

import java.util.Scanner;
import java.util.Date;
import java.util.List;

import com.kce.service.AdminService;
import com.kce.service.CashierService;
import com.kce.service.StudentService;
import com.kce.bean.Payment;
import com.kce.bean.Student;
import com.kce.bean.Transaction;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AdminService adminService = new AdminService();
        CashierService cashierService = new CashierService();
        StudentService studentService = new StudentService();
        boolean loop = true;
        while(loop) {
        System.out.println("=== Student Fine Management System ===");
        System.out.println("Login as: 1. Admin  2. Cashier  3. Student 4.Exit");
        int roleChoice = sc.nextInt();
        
        switch (roleChoice) {
            case 1: 
                System.out.println("Admin Menu:");
                System.out.println("1. View all payments");
                System.out.println("2. Filter payments by fine type");
                System.out.println("3. Filter payments by student");
                System.out.println("4. Filter payments by date");
                System.out.println("5. Filter fine type within date");
                System.out.println("6. Add payment");
                System.out.println("7. Update payment");
                System.out.println("8. Delete payment");
                int adminChoice = sc.nextInt();

                switch (adminChoice) {
                    case 1:
                        List<Payment> allPayments = adminService.viewAllPayment();
                        System.out.println(allPayments);
                        break;
                    case 2:
                        System.out.print("Enter fine type: ");
                        String fineType = sc.next();
                        System.out.println(adminService.filterPaymentsByFinetype(fineType));
                        break;
                    case 3:
                        System.out.print("Enter student ID: ");
                        int sid = sc.nextInt();
                        System.out.println(adminService.filterPaymentsByStudent(sid));
                        break;
                    case 4:
                        System.out.print("Enter date (yyyy-mm-dd): ");
                        Date date = new Date();
                        System.out.println(adminService.filterPaymentsByDate(date));
                        break;
                    case 5:
                        System.out.print("Enter fine type: ");
                        String ft = sc.next();
                        Date d = new Date();
                        System.out.println(adminService.filterPaymentsByFineWithDate(ft, d));
                        break;
                    case 6:
                        System.out.print("Enter studentId, fineType, amount, cashierId: ");
                        int stId = sc.nextInt();
                        String fType = sc.next();
                        double amt = sc.nextDouble();
                        int cId = sc.nextInt();
                        adminService.addPayment(stId, fType, amt, new Date(), cId);
                        System.out.println("Payment added.");
                        break;
                    case 7:
                        System.out.print("Enter paymentId, studentId, fineType, amount, cashierId: ");
                        int pid = sc.nextInt();
                        int stuId = sc.nextInt();
                        String fT = sc.next();
                        double am = sc.nextDouble();
                        int caId = sc.nextInt();
                        adminService.updatePayment(pid, stuId, fT, am, new Date(), caId);
                        System.out.println("Payment updated.");
                        break;
                    case 8:
                        System.out.print("Enter paymentId: ");
                        int delId = sc.nextInt();
                        adminService.deletePayment(delId);
                        System.out.println("Payment deleted.");
                        break;
                }
                break;

            case 2: 
                System.out.println("Cashier Menu:");
                System.out.println("1. Add payment");
                System.out.println("2. Update payment");
                System.out.println("3. Delete payment");
                int cashierChoice = sc.nextInt();

                switch (cashierChoice) {
                    case 1:
                        System.out.print("Enter studentId, fineType, amount: ");
                        int stId = sc.nextInt();
                        String fType = sc.next();
                        double amt = sc.nextDouble();
                        cashierService.addPayment(stId, fType, amt, new Date(), 101);
                        System.out.println("Payment added.");
                        break;
                    case 2:
                        System.out.print("Enter paymentId, studentId, fineType, amount: ");
                        int pid = sc.nextInt();
                        int stuId = sc.nextInt();
                        String fT = sc.next();
                        double am = sc.nextDouble();
                        cashierService.updatePayment(pid, stuId, fT, am, new Date(), 101);
                        System.out.println("Payment updated.");
                        break;
                    case 3:
                        System.out.print("Enter paymentId: ");
                        int delId = sc.nextInt();
                        cashierService.deletePayment(delId);
                        System.out.println("Payment deleted.");
                        break;
                }
                break;

            case 3: 
                System.out.println("Student Menu:");
                System.out.println("1. View profile");
                System.out.println("2. Edit profile");
                System.out.println("3. View transactions");
                System.out.println("4. View balance");
                int studentChoice = sc.nextInt();

                switch (studentChoice) {
                    case 1:
                        System.out.print("Enter studentId: ");
                        int sid = sc.nextInt();
                        Student s = studentService.viewProfile(sid);
                        System.out.println(s);
                        break;
                    case 2:
                        System.out.print("Enter studentId, name, dept, year,Balance: ");
                        int stId = sc.nextInt();
                        String name = sc.next();
                        String dept = sc.next();
                        int year = sc.nextInt();
                        Double balance = sc.nextDouble();
                        studentService.editProfile(stId, name, dept, year,balance);
                        System.out.println("Profile updated.");
                        break;
                    case 3:
                        System.out.print("Enter studentId: ");
                        int stid = sc.nextInt();
                        List<Transaction> trans = studentService.viewTransactions(stid);
                        System.out.println(trans);
                        break;
                    case 4:
                        System.out.print("Enter studentId: ");
                        int studId = sc.nextInt();
                        double bal = studentService.viewBalance(studId);
                        System.out.println("Balance: " + bal);
                        break;
                }
                break;

            case 4:
            	loop = false;
            	System.out.print("Exiting");
            	break;
            default:
                System.out.println("Invalid role choice.");
        }
        }
        sc.close();
    }
}
