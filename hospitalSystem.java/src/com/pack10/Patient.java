package com.pack10;

public class Patient 
{
	    int patientId;
	    String name;
	    int age;

	    public Patient(int patientId, String name, int age) {
	        this.patientId = patientId;
	        this.name = name;
	        this.age = age;
	    }

	    public void showPatient() {
	        System.out.println("ID: " + patientId + " | Name: " + name + " | Age: " + age);
	    }
	}

