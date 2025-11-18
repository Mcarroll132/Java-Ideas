package com.lab3.test;

public class Bird {

	public Bird(String species, int age, int speed, boolean canFly ) {
		
		if (age <= 0) {
			throw new IllegalArgumentException ("Age must be more than zero");
		}
		this.age = age;
		this.canFly = canFly;
		this.speed = speed;
		this.species = species;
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

	/**
	 * @return the canFly
	 */
	public boolean isCanFly() {
		return canFly;
	}

	/**
	 * @param canFly the canFly to set
	 */
	public void setCanFly(boolean canFly) {
		this.canFly = canFly;
	}

	
	public void move(int increase) {
		this.speed += increase;
		System.out.println("the speed is now " + speed);
	}
	
	public void SlowDown(int decrease) {
		this.speed -= decrease;
		System.out.println("the speed is now " + speed);
	}
	
	public String toString() {
		return	"The Bird is a " + getSpecies() + ". The age is " + getAge()  + " its speed is " + getSpeed() + " and can it fly? " + isCanFly();
		
		}
	
	
	private int age;
	private int speed;
	private boolean canFly;

	



}
