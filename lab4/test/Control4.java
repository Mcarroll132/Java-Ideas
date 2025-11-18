package com.lab4.test;

public class Control4 {

	public static void main(String[] args) {
		
		Employee[] myArray = new Employee[3]; 
		myArray[0] = new Employee("John", "Smith", 60000);
		myArray[1] = new HourlyEmployee("Mary", "Smith", 20, 10);
		myArray[2] = new SalesEmployee("Alice", "Smith", 30000, 10000);
		
		System.out.println(myArray[0]);
		System.out.println(myArray[1]);
		System.out.println(myArray[2]);
		
		
		
		//Employee E1 = new Employee("John", "Smith", 1234, 60000);
		//HourlyEmployee E2 = new HourlyEmployee("Mary", "Smith", 1243, 0, 20, 10);
		//System.out.println(E1);
		//System.out.println("Their monthly salary is $" + E1.calculatePay());
		//System.out.println(E2);
		//System.out.println("Their pay is $" + E2.calculatePay());
		// SalesEmployee E3 = new SalesEmployee("Alice", "Smith", 2333, 30000, 4000);
		//System.out.println(E3);
		// TODO Auto-generated method stub

	}

}
