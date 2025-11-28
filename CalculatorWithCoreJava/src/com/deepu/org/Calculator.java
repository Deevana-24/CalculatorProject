package com.deepu.org;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JTextField;

public class Calculator extends JFrame{ //JFrame is used to create graphical interfaces

	// Declare JTextField to create an aria for textfield  in console	
	JTextField text;  
	
	//declare button panel
	ButtonPanel buttonPanel;
	
	//declare action listener
	ActionHandler actionHandler;
	
	
	//create constructor
	public Calculator() {
		
		
		
		//JFRAME INBUILT METHODS
		
		//create text ....changes in console
		setLayout(new BorderLayout());//BorderLayout is an inbuilt class..we are using this class for console
		text=new JTextField(); // intialise JTextField
		text.setEditable(false); //to make non editable
		text.setFont(new Font("arial",Font.BOLD,30));//setting font style
		text.setHorizontalAlignment(JTextField.RIGHT); // align text to the right
				
		add(text,BorderLayout.NORTH);//used to set where we want to see console POSITION 
		
		//INITIALIZE ActionHandler
		actionHandler = new ActionHandler(text); //through this actionhandler button will work.
		
		//INTIALIZE ButtonPanel
		buttonPanel= new ButtonPanel(actionHandler);
		add(buttonPanel,BorderLayout.CENTER);
		
		//creatimg frame
		setTitle("CALCULATOR"); //for create title
		setSize(300,400);//for sizes
		setVisible(true); //used to visible interface
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//To close defaultly
	}
	
	
	private void setTittle(String string) {

		
}
public static void main(String[] args) {

	new Calculator();	
		
		
	}

}
