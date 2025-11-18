package com.lab8.test;

public class Job {


    
    private String role;

    public Job(String role) {
        setRole(role);
    }

    public void setRole(String role) {
        this.role = role;
        
        FileProcessor fp = new FileProcessor();
        
        fp.openFile("roles (1).txt");

        fp.readAndPrintFile();
    }

    @Override
    public String toString() {
    	String jobs = "This job is a " + role + " Job";
        
        
       
        FileProcessor fp = new FileProcessor();
        fp.WriteToFile("jobs.txt", jobs);

        return jobs;
        
    }
}
