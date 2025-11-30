package com.pack10;

import java.util.*;

	public class HospitalSystem {

	    ArrayList<Patient> patients = new ArrayList<>();
	    ArrayList<Doctor> doctors = new ArrayList<>();
	    ArrayList<Appointment> appointments = new ArrayList<>();

	    Random rand = new Random();

	    // add patient
	    public void addPatient(String name, int age) {
	        int id = rand.nextInt(9000) + 1000;
	        Patient p = new Patient(id, name, age);
	        patients.add(p);
	        System.out.println("Patient added successfully!");
	        p.showPatient();
	    }

	    // add doctor
	    public void addDoctor(String name, String specialization) {
	        int id = rand.nextInt(900) + 100;
	        Doctor d = new Doctor(id, name, specialization);
	        doctors.add(d);
	        System.out.println("Doctor added successfully!");
	        d.showDoctor();
	    }

	    // show all doctors
	    public void showDoctors() {
	        if (doctors.isEmpty()) {
	            System.out.println("No doctors available.");
	            return;
	        }
	        System.out.println("\n=== DOCTOR LIST ===");
	        for (Doctor d : doctors) d.showDoctor();
	    }

	    // book appointment
	    public void bookAppointment(int patientId, int doctorId) {
	        Patient p = null;
	        Doctor d = null;

	        for (Patient pat : patients) {
	            if (pat.patientId == patientId) p = pat;
	        }
	        for (Doctor doc : doctors) {
	            if (doc.doctorId == doctorId) d = doc;
	        }

	        if (p == null || d == null) {
	            System.out.println("Invalid Patient or Doctor ID!");
	            return;
	        }

	        int apptId = rand.nextInt(90000) + 10000;
	        Appointment ap = new Appointment(apptId, p, d);
	        appointments.add(ap);

	        System.out.println("Appointment booked successfully!");
	        ap.showAppointment();
	    }

	    // view appointments
	    public void viewAppointments() {
	        if (appointments.isEmpty()) {
	            System.out.println("No appointments.");
	            return;
	        }

	        System.out.println("\n=== APPOINTMENT LIST ===");
	        for (Appointment ap : appointments) {
	            ap.showAppointment();
	        }
	    }
	}

