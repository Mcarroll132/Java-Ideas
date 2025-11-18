package com.lab1.test;

public class Customer {

	private String FirstName;
	private String Surname;
	private String City;
	private int CustomerNumber;
	
	
	//public Customer
	
	public Customer(String FirstName, String Surname, String City) {
		
		this.FirstName = FirstName;
		this.Surname = Surname;
		this.City = City;
		
	}
	
		public Customer(String FirstName, String Surname, String City, int CustomerNumber) {
		
		this.FirstName = FirstName;
		this.Surname = Surname;
		this.City = City;
		this.CustomerNumber = CustomerNumber;
}	
	
	
		//public String getFirstName() {
			//return FirstName;
		
		//}
	
		
		public String toString() {
	return	"Their name is " + this.FirstName + " " + this.Surname + ", they live in " + this.City + " and their customer number is " + this.CustomerNumber;
	
	}
}
	
		

	


