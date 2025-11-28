package com.deepu.org;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;


//TO CREATE BUTTON  FOR CALCULATOR BY USING THIS BUTTONPANEL CALSS

public class ButtonPanel extends JPanel{
//it has all capabilities from JPanel which used to do operations in button panel
	
	//create buttons import JButton inbuilt class
	JButton[] numberButtons;// to hold 0 to 9
	
	

	//cretae buttons to handle operators in calculator
	JButton add,subtract, multiply, divide, clear, equals;
	
	//declare ActionHandler..used to  do actions to display when  we click the button 
	ActionHandler actionHandler;
	
	//constructor ..when we call the constructor automatically objects also initialized.
	public ButtonPanel(ActionHandler actionHandler) {
		
		this.actionHandler=actionHandler;
		
		// create Gridlayout object by using setLayout() method
		setLayout(new GridLayout(4,4,5,5));//--> 4 rows 4 colums, gaps 5 verticals 5
		
		
		//***************CREATE BUTTONS************
		
		//initialize above buttons
		numberButtons=new JButton[10];
		
		for(int i=0; i<=9;i++) {
			
			//numberButton is in string type..so converting to int type and display on JPannel/button
			numberButtons[i]=new JButton(String.valueOf(i));
			System.out.println("numberButtons : "+String.valueOf(i));
			//provide styles and size     import Font class
			numberButtons[i].setFont(new Font("Arial",Font.BOLD,12));
	        //import Dimensions class
			numberButtons[i].setPreferredSize(new Dimension(40,40));
		    //add ActionListener to ButtonPanel for doing actions on display
			numberButtons[i].addActionListener(actionHandler);
			
			
			//DISPLAY BUTTONS
			//add buttons to the panel
			//add(numberButtons[i]);
			}
		
		// initialize operators buttons
		
		add= new JButton("+");
		subtract= new JButton("-");
		divide =new JButton("/");
		multiply = new JButton("*");
		clear = new JButton("C");
		equals = new JButton("=");
		
		//create an array for above oprators buttons
		JButton[] operations= {add,subtract,divide,multiply,clear,equals};
		
		//adding styles to operator buttons
		for(JButton btn:operations) {
			
			//provide styles and size     import Font class
			btn.setFont(new Font("Arial",Font.BOLD,12));
	        //                              import Dimensions class
			btn.setPreferredSize(new Dimension(40,40));
		  //add ActionListener to ButtonPanel for doing actions on display
			btn.addActionListener(actionHandler);
			
			
			//DISPLAY BUTTONS
			//add buttons to the panel
			//add(btn);
			
		}
		 // Arrange buttons in a calculator-like layout
        add(numberButtons[7]);
        add(numberButtons[8]);
        add(numberButtons[9]);
        add(divide);

        add(numberButtons[4]);
        add(numberButtons[5]);
        add(numberButtons[6]);
        add(multiply);

        add(numberButtons[1]);
        add(numberButtons[2]);
        add(numberButtons[3]);
        add(subtract);

        add(numberButtons[0]);
        add(clear);
        add(equals);
        add(add);
	}

	
	
}

