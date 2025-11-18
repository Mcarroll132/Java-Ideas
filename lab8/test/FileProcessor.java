package com.lab8.test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class FileProcessor {

	 private File file;

	
	    public void openFile(String filename) {
	        try {
	            file = new File(filename);
	            if (!file.exists()) {
	                System.out.println("File not found: " + filename);
	            } else {
	                System.out.println("File opened successfully: " + filename);
	            }
	        } catch (Exception e) {
	            System.out.println("unexpected error while opening the file: " + e.getMessage());
	        }
	    }

	   
	    public void readAndPrintFile() {
	        if (file == null) {
	            System.out.println("No file has been opened yet.");
	            return;
	        }

	        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
	            String line;
	            System.out.println("\n File Contents");
	            while ((line = reader.readLine()) != null) {
	                System.out.println(line);
	            }
	            System.out.println("End of file");
	        } catch (FileNotFoundException e) {
	            System.out.println("Error: The file could not be found");
	        } catch (IOException e) {
	            System.out.println("Error reading from file: " + e.getMessage());
	        }
	    }
	    public void WriteToFile(String filename, String line) {
	    	
	    	 try (PrintWriter writer = new PrintWriter(new java.io.FileWriter(filename, true))) {
	             writer.println(line);
	         } catch (IOException e) {
	             System.out.println("Error writing to file: " + e.getMessage());
	         }
	  }

	  
	    public void testFileExists(String filename) {
	        File f = new File(filename);
	        if (f.exists()) {
	            System.out.println("File exists! Location: " + f.getAbsolutePath());
	        } else {
	            System.out.println("File does NOT exist yet: " + filename);
	        }
	    }
	}
