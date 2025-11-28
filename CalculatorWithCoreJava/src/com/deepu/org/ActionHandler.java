package com.deepu.org;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JTextField;

// THIS CALSS IS USED TO GIVE INPUTS FROM CONSOLE AND PRINT THAT INPUT IN CONSOLE
                       //TO HOLD ACTION LISTENER


public class ActionHandler implements ActionListener {

	
	JTextField text; //TextField holds console so declare JtextField
	int num1, num2, result; //we need two operands to do any operation
	char operator;//to hold operations which is clicked by end user
	boolean operatorPressed;//user may use this buttons or may not.
	
	
	
	public ActionHandler(JTextField text) {

		//initiallize above variables textfield
		this.text=text;
		this.operatorPressed=false;
	}
    private void operatorPressed(boolean b) {
		// TODO Auto-generated method stub
		
	}
    
	@Override
	public void actionPerformed(ActionEvent e) {
//             *****************FOR NUMBER BUTTONS**************************
		//to store input which is clicked by end user
		
		String command = e.getActionCommand();
		//              index                  
		if(command.charAt(0)>='0' && command.charAt(0)<='9') {
			
			if(operatorPressed) {
				text.setText(command);
				operatorPressed=false;
				
			} else {
				
				text.setText(text.getText()+command);//uesd to display inputs in console
			
			}
			//************FOR OPERATOR BUTTONS***********
		}
		//if user enters C to clear the console
			else if(command.charAt(0)=='C'){ 
				text.setText(""); //it will clear console
				num1=num2=result=0; //all will become 0 after clear the console
				operatorPressed=false;
				
			}
		//if user enter = operator
			else if(command.charAt(0)=='=') {
				num2=Integer.parseInt(text.getText());// to convert String to double
				
				switch(operator) {
				
				case '+':
					result =num1+num2;
					break;
				case '-':
					result=num1-num2;
					break;
				case '/':
					if(num2!=0) {
						result=num1/num2;
					}
					else {
						text.setText("error");
						return;
						
					}
					break;
					}
		//converting double into string  to display on console
		  text.setText(String.valueOf(result));
		  operatorPressed=false;
		  }
    
	    else {
	    	if(!text.getText().isEmpty()) {
	    		num1 = Integer.parseInt(text.getText());
	    		operator=command.charAt(0);
	    		operatorPressed=true;
	    	}
	    	}
		}
}



