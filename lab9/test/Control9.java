package com.lab9.test;

import java.util.ArrayList;

public class Control9 {
	public static void main(String[] args) {
		
		 new Gui("Gui lab9");
		 
		ArrayList<Person> people = new ArrayList<>();
		
		people.add(new Person("John", "Smith", "New York"));
		people.add(new Person("Alex", "Smith", "Dublin"));
		people.add(new Person("Mike", "Smith", "Cork"));
		people.add(new Person("Noah", "Smith", "Paris"));
		people.add(new Person("James", "Smith", "London"));
		people.add(new Person("Sam", "Smith", "Berlin"));
		
		 System.out.println("The lenght of the array is " + people.size());
		 
		 for (Person i : people) {
		      System.out.println(i);
		    }
		
		 ArrayList<Person> copyOfPeople = new ArrayList<>(people);
		 
		 
		 System.out.println("This is the copy" + copyOfPeople);
		 
		 
		 
	}

}
