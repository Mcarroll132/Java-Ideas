package com.lab3.test;

public class Control3 {

	
	public static void main(String[] args ) {
		Mammal dog = new Mammal("Dog", 2, 4, 20 );
		
		System.out.println(dog);
		dog.move(5);
		dog.SlowDown(2);
		
		Bird Dove = new Bird("Dove", 2, 20, true );
		System.out.println(Dove);
		Dove.move(5);
		Dove.SlowDown(2);
	}
}
