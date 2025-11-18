package com.lab4.test;

public class SalesEmployee extends Employee {
	private double comissionEarned;
	public SalesEmployee(String firstName, String surName, double annualSalary, double comissionEarned) {
		super(firstName, surName, comissionEarned);
		
		this.comissionEarned =comissionEarned;
		// TODO Auto-generated constructor stub
	}
	
	

	/**
	 * @return the comissionEarned
	 */
	public double getComissionEarned() {
		return comissionEarned;
	}


	/**
	 * @param comissionEarned the comissionEarned to set
	 */
	public void setComissionEarned(double comissionEarned) {
		this.comissionEarned = comissionEarned;
	}

	
	
	public String toString() {
		return "The comission based employee name is " + getFirstName() + " " + getSurName() + ". Their staff number is " + getStaffNumber() + " and their income is " + calculatePay();  
	}
	@Override
	public double calculatePay() {
		return (getAnnualSalary() / 12) + comissionEarned;
	}
	
	

	
}
