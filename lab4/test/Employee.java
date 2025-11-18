package com.lab4.test;

public class Employee {
	
	
	
	private String firstName;
	private String surName;
	private int staffNumber;
	private double annualSalary;
	
	private static int nextStaffNumber = 1000;
	
	public Employee(String firstName, String surName, double annualSalary) {
		
	this.annualSalary = annualSalary;
	this.firstName = firstName;
	this.surName = surName;
	this.staffNumber = nextStaffNumber++; 
		
	}

	
	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}


	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	/**
	 * @return the surName
	 */
	public String getSurName() {
		return surName;
	}


	/**
	 * @param surName the surName to set
	 */
	public void setSurName(String surName) {
		this.surName = surName;
	}


	/**
	 * @return the staffNumber
	 */
	public int getStaffNumber() {
		return staffNumber;
	}


	/**
	 * @param staffNumber the staffNumber to set
	 */
	public void setStaffNumber(int staffNumber) {
		this.staffNumber = staffNumber;
	}


	/**
	 * @return the annualSalary
	 */
	public double getAnnualSalary() {
		return annualSalary;
	}


	/**
	 * @param annualSalary the annualSalary to set
	 */
	public void setAnnualSalary(double annualSalary) {
		this.annualSalary = annualSalary;
	}
	@Override 
	public String toString() {
		return	"The employee name is " + getFirstName() +" " + getSurName() + ". Their staff number is " + getStaffNumber() + " and their salary is " + getAnnualSalary();
		
		}
	
	public double calculatePay() {
		return annualSalary / 12;
	}

	public double calculatePay(double tax) {
		
		return annualSalary / 12 - tax ;
	}


}

