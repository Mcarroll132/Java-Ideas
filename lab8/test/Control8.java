package com.lab8.test;

public class Control8 {

	
	public static void main(String[] args) {
		

		FileProcessor fp = new FileProcessor();
 
		fp.openFile("jobs.txt");

        fp.readAndPrintFile();
		

		  
		
		//FileProcessor fp = new FileProcessor();
 
       // fp.openFile("roles (1).txt");

        //fp.readAndPrintFile();
        
        Job Job0 = new Job ("analyst");
        Job Job1 = new Job("Software Engineer");
        Job Job2 = new Job("Line Manager");
        	
        System.out.println(Job0);
        System.out.println(Job1);
        System.out.println(Job2);
       
	}
}
