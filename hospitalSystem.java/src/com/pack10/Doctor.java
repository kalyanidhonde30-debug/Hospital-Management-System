package com.pack10;

public class Doctor 
{
	    int doctorId;
	    String name;
	    String specialization;

	    public Doctor(int doctorId, String name, String specialization) {
	        this.doctorId = doctorId;
	        this.name = name;
	        this.specialization = specialization;
	    }

	    public void showDoctor() {
	        System.out.println("ID: " + doctorId + " | Dr. " + name + " | " + specialization);
	    }
	}


