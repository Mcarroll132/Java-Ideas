package com.lab9.test;


import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JTextField;

public class Gui extends JFrame implements ActionListener, MouseListener {

	

	
    JButton button1, button2;
    JLabel label1, redLabel;
    JPanel panel1, redPanel;
   
    JTextField field1; 
    JTextField field2;
    JTextField field3;
    private ArrayList<Person> people;
	private String firstname;
	private String surName;
	private String city;
    
    Gui(String title) {
    	 super(title);
    	people = new ArrayList<>();
       
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // important for closing the window

        button1 = new JButton("Save");
        button2 = new JButton("Show all");
        button1.addActionListener(this);
        button2.addActionListener(this);
        
        field1 = new JTextField("FirstName");
        
        field2 = new JTextField("SurName");
        field3 = new JTextField("City");
        field1.addActionListener(this);
        
       
        
        		
        
        button1.setToolTipText("This button is displaying a tip");
       
        panel1 = new JPanel();

        panel1.add(button1);
        panel1.add(button2);
       
        panel1.add(field1);
        panel1.add(field2);
        panel1.add(field3);
       
        
        add(panel1);

        setVisible(true); // make the frame appear
    }
    
    
    
    public void SavePerson() {
    	
    	String firstName = field1.getText().trim();
    	String surName = field2.getText().trim();
    	String city = field3.getText().trim();
    
    
    
    if (firstName.isEmpty() || surName.isEmpty() || city.isEmpty()){
    	JOptionPane.showMessageDialog(this, "Please fill all boxes in");
    	return;
    	}
    
    }
    
    Person newPerson = new Person(firstname, surName, city);
   
    
    
    public void actionPerformed(ActionEvent e ) {
    	if (e.getSource() == button1)
    		//JOptionPane.showMessageDialog(this, "button 1 clicked");{
    		if  (e.getSource() == button2 )
    		JOptionPane.showMessageDialog(this, "button 2 clicked");{
    		if (e.getSource() == field1);
    		String name = field1.getText();
    		String surname = field2.getText();
    		String city = field3.getText();
    		JOptionPane.showMessageDialog(this, "person entered is " + name + " "+ surname + " From " + city  );
    		}
    	}
    

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(this, "panel clicked");
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(this, "right click");
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(this, "released");
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(this, "mouse exited	");
	}
   
}

