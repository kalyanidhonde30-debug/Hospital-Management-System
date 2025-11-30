package com.pack10;

public class Appointment 
{
	    int appointmentId;
	    Patient patient;
	    Doctor doctor;

	    public Appointment(int appointmentId, Patient patient, Doctor doctor) {
	        this.appointmentId = appointmentId;
	        this.patient = patient;
	        this.doctor = doctor;
	    }

	    public void showAppointment() {
	        System.out.println("Appointment ID: " + appointmentId);
	        System.out.println("Patient: " + patient.name + " (" + patient.patientId + ")");
	        System.out.println("Doctor: Dr. " + doctor.name + " | " + doctor.specialization);
	        System.out.println("------------------------------");
	    }
	}


