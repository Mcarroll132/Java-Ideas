package com.lab3.test;

public class Mammal extends Animal {
	//private int Age;
	private int Legs;
	//private int Speed
	
	
	public Mammal(String Species, int age, int legs, int speed) {
		super(Species, age, speed);
		if (age <= 0) {
			throw new IllegalArgumentException ("Age must be more than zero");
		}
		
		this.Legs = legs;
	
		
		
	}
	
	
	/*private String Species;
	
	  @return the species
	
	public String getSpecies() {
		return Species;
	}
	
	  @param species the species to set
	 
	public void setSpecies(String species) {
		Species = species;
	}
	
	  @return the age
	 
	public int getAge() {
		return Age;
	}
	
	  @param age the age to set
	 
	public void setAge(int age) {
		Age = age;
	}
	*/
	
	public int getLegs() {
		return Legs;
	}
	/**
	 * @param legs the legs to set
	 */
	public void setLegs(int legs) {
		Legs = legs;
	}
	
	
	
	/**
	 * @return the speed
	 */
	public int getSpeed() {
		return Speed;
	}
	/**
	 * @param speed the speed to set
	 */
	public void setSpeed(int speed) {
		Speed = speed;
	}
	
	
	public void move(int increase) {
		this.Speed += increase;
		System.out.println("the speed is now " + Speed);
	}
	
	public void SlowDown(int decrease) {
		this.Speed -= decrease;
		System.out.println("the speed is now " + Speed);
	}
	
	public String toString() {
		return	"The Mammal is a " + getSpecies() + ". The age is " + getAge() + ". It has " + getLegs() + " Legs " + "and its speed is " + getSpeed();
		
		}
	
	
	

}
