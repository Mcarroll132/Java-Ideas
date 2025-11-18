package com.lab9.test;

public class Person {
	
	private String FirstName;
	private String SurName;
	private String City;
	
	public Person(String firstName, String surName, String city) {
		super();
		FirstName = firstName;
		SurName = surName;
		City = city;
	}

	
	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return FirstName;
	}
	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		FirstName = firstName;
	}
	/**
	 * @return the surName
	 */
	public String getSurName() {
		return SurName;
	}
	/**
	 * @param surName the surName to set
	 */
	public void setSurName(String surName) {
		SurName = surName;
	}
	/**
	 * @return the city
	 */
	public String getCity() {
		return City;
	}
	/**
	 * @param city the city to set
	 */
	public void setCity(String city) {
		City = city;
	}


	@Override
	public String toString() {
		return "Their Name is " + FirstName + " " + SurName + " They live in " + City;
	}
	
	

}
