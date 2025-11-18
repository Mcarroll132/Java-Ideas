package com.lab4.test;

public class HourlyEmployee extends Employee  {
	
	private double hourlyRate;
	private double hoursWorked;
	
	public HourlyEmployee(String firstName, String surName, double hourlyRate, double hoursWorked) {
		super(firstName, surName, 0);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
		
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * @return the hoursWorked
	 */
	public double getHoursWorked() {
		return hoursWorked;
	}

	/**
	 * @param hoursWorked the hoursWorked to set
	 */
	public void setHoursWorked(double hoursWorked) {
		this.hoursWorked = hoursWorked;
	}

	/**
	 * @return the hourlyRate
	 */
	public double getHourlyRate() {
		return hourlyRate;
	}

	/**
	 * @param hourlyRate the hourlyRate to set
	 */
	public void setHourlyRate(double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}

	@Override
	public double calculatePay() {
		return hourlyRate * hoursWorked;
	}

	@Override
	public String toString() {
		return "The Hourly employee name is " + getFirstName() + " " + getSurName() + ". Their staff number is " + getStaffNumber() + " and their income is " + calculatePay();  
	}
	

	

}
