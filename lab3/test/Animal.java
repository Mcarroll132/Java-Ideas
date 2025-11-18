package com.lab3.test;

public class Animal {
	
	
public Animal(String species, int age, int speed) {
		
		if (age <= 0) {
			throw new IllegalArgumentException ("Age must be more than zero");
		}
		this.species = species;
		this.age = age;
		this.speed = speed;
		
		}
	
	
	private String species;
	/**
	 * @return the species
	 */
	public String getSpecies() {
		return species;
	}

	/**
	 * @param species the species to set
	 */
	public void setSpecies(String species) {
		this.species = species;
	}

	/**
	 * @return the age
	 */
	public int getAge() {
		return age;
	}

	/**
	 * @param age the age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * @return the speed
	 */
	public int getSpeed() {
		return speed;
	}

	/**
	 * @param speed the speed to set
	 */
	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public void move(int increase) {
		this.speed += increase;
		System.out.println("the speed is now " + speed);
	}
	
	public void SlowDown(int decrease) {
		this.speed -= decrease;
		System.out.println("the speed is now " + speed);
	}
	
	
	@Override
	public String toString() {
		return	"The Animal is a " + getSpecies() + ". The age is " + getAge() + " and its speed is " + getSpeed();
		
		}
	
	public void makeSound() {
		System.out.println("grrr");
	}
	
	
	private int age;
	private int speed;


	
}
