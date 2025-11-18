package com.lab6.test;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JTextField;

public class BasicGui extends JFrame implements ActionListener, MouseListener  {




	
    JButton button1, button2, button3, button4;
    JLabel label1, redLabel;
    JPanel panel1, redPanel;
    JScrollBar bar1;
    JTextField field1;
    
    
    BasicGui(String title) {
        super(title);
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // important for closing the window

        button1 = new JButton("Save");
        button2 = new JButton("Click here");
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3 = new JButton("Exit");
        button4 = new JButton("Enter");
        field1 = new JTextField("name");
        field1.addActionListener(this);
        bar1 = new JScrollBar();
       
        
        		
        
        button1.setToolTipText("This button is displaying a tip");
       
        panel1 = new JPanel();

        panel1.add(button1);
        panel1.add(button2);
        panel1.add(button3);
        panel1.add(button4);
        panel1.add(bar1);
        panel1.add(field1);
      
        redPanel = new JPanel();
        redPanel.setBackground(Color.RED); // set background to red
        redLabel = new JLabel("redlabel");
        redPanel.add(redLabel);
        
        add(redPanel, "South"); // using BorderLayout default position

  
        redPanel.addMouseListener(this);
        redPanel.setToolTipText("This button is displaying a tip (red panel");
        
        add(panel1);

        setVisible(true); // make the frame appear
    }

    public void actionPerformed(ActionEvent e ) {
    	if (e.getSource() == button1)
    		JOptionPane.showMessageDialog(this, "button 1 clicked");{
    		if  (e.getSource() == button2 )
    		JOptionPane.showMessageDialog(this, "button 2 clicked");{
    		if (e.getSource() == field1);
    		String name = field1.getText();
    		JOptionPane.showMessageDialog(this, "name entered is " + name );
    		}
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
