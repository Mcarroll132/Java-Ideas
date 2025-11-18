package com.lab2.test;



public class Controlx {
	
	public static void main(String[] args ) {
		
		
		Song Song1 = new Song ("Yellow", "Coldlay", 4);
		Song Song2 = new Song ("Queen", "Queen", 50);
		Song Song3 = new Song ("Cmat", "CMAT", 50);
		
		System.out.println(Song1);
		System.out.println(Song2);
		System.out.println(Song3);
		Song1.PlaySample();
		Song2.PlaySample();
		Song3.PlaySample();
		
		//getters called
		System.out.println(Song1.getDurationSeconds());
		System.out.println(Song1.getArtist());
		System.out.println(Song1.getSongTitle());
		// setters called
		Song1.setSongTitle("sparks");
		Song1.setArtist("Queen");
		Song1.setDurationSeconds(51);
		System.out.println(Song1);
		
	}
}
