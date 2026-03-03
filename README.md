## Student Fine Management System – Console Based Project


## 📌 Overview
The Student Fine Management System is a console-based Java application that computerizes the activities of student fine management.
It supports Admin, Cashier, and Student roles, each with specific permissions, and includes common features like user registration and login.

## 🎯 Features
    1. Admin 
    View all student payments 
    
    Filter payments by fine type 
    
    Filter payments by student 
    
    Filter payments by date 
    
    Filter specific fine type within date range 
    
    Add payment 
    
    Update payment 
    
    Delete payment 

    2. Cashier 
    Add payment 
    
    Update payment 
    
    Delete payment 
    
    3. Student 
    View profile 
    
    Edit profile 
    
    View personal transactions
    
    View current balance in the fund 

    4. Common Features 
    User Registration 

    User Login (role-based access)
    
    🏗️ Low-Level Design (LLD)
    Bean Classes
    User → Login credentials & role-based access
    
    Student → Student details & balance
    
    Cashier → Cashier details (optional, role can be handled via User)
    
    FineType → Categories of fines
    
    Payment → Fine payment details
    
    Transaction → Student’s payment history
    
    Relationships
    User ↔ Student (One-to-One)
    
    Student ↔ Payment (One-to-Many)
    
    Payment ↔ FineType (Many-to-One)
    
    Student ↔ Transaction (One-to-Many)

## 📂 Project Structure

    Student-Fine-Management-System/
    │
    ├── src/
    │   ├── com/kce/bean/
    │   │   ├── User.java
    │   │   ├── Student.java
    │   │   ├── Cashier.java
    │   │   ├── FineType.java
    │   │   ├── Payment.java
    │   │   └── Transaction.java
    │   │
    │   ├── com/kce/service/
    │   │   ├── AdminService.java
    │   │   ├── CashierService.java
    │   │   └── StudentService.java
    │   │
    │   └── com/kce/main/
    │       └── Main.java
    │
    └── README.md

## ▶️ How to Run
Compile the project:

javac -d bin src/com/kce/**/*.java
Run the main program:

java com.kce.main.Main
Choose your role (Admin, Cashier, Student) from the console menu.

Perform operations using the switch-case menus.

## Screenshots

<img width="946" height="439" alt="image" src="https://github.com/user-attachments/assets/35ed053f-03e8-489e-938c-3e415a9e1e97" />

<img width="1502" height="340" alt="image" src="https://github.com/user-attachments/assets/ed5fd126-070a-4067-a78b-e1fc6479bf08" />

<img width="1259" height="531" alt="image" src="https://github.com/user-attachments/assets/d759be79-b70b-4319-8556-1ed4db773983" />


