package com.pack10;

import java.util.*;

	public class Main {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        HospitalSystem hs = new HospitalSystem();
	        int choice;

	        do {
	            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
	            System.out.println("1. Add Patient");
	            System.out.println("2. Add Doctor");
	            System.out.println("3. View Doctors");
	            System.out.println("4. Book Appointment");
	            System.out.println("5. View Appointments");
	            System.out.println("6. Exit");
	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    sc.nextLine();
	                    System.out.print("Enter Patient Name: ");
	                    String pname = sc.nextLine();
	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();
	                    hs.addPatient(pname, age);
	                    break;

	                case 2:
	                    sc.nextLine();
	                    System.out.print("Enter Doctor Name: ");
	                    String dname = sc.nextLine();
	                    System.out.print("Enter Specialization: ");
	                    String sp = sc.nextLine();
	                    hs.addDoctor(dname, sp);
	                    break;

	                case 3:
	                    hs.showDoctors();
	                    break;

	                case 4:
	                    System.out.print("Enter Patient ID: ");
	                    int pid = sc.nextInt();
	                    System.out.print("Enter Doctor ID: ");
	                    int did = sc.nextInt();
	                    hs.bookAppointment(pid, did);
	                    break;

	                case 5:
	                    hs.viewAppointments();
	                    break;

	                case 6:
	                    System.out.println("Thank you!");
	                    break;
	            }

	        } while (choice != 6);

	        sc.close();
	    }
	}

