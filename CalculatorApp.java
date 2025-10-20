import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp implements ActionListener {
	
	//Declaration of the J elements and variables that will be used for the calculator app. in this case a JFrame and JPanel will be used
    JFrame frame;
    JTextField textfield;
    JButton[] numberButtons = new JButton[10];
    JButton[] functionButtons = new JButton[10];
    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton;
    JButton squareButton, expButton;

    JPanel panel;
    Font myFont = new Font("Arial", Font.BOLD, 24);
    	
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    CalculatorApp() {
        frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 550);
        frame.setLayout(null);
        //setting up the textfield background, font, bounds and ensuring the user can edit the numbers using the textfield, only through buttons
        textfield = new JTextField();
        textfield.setBackground(Color.PINK);
        textfield.setBounds(30, 25, 330, 50);
        textfield.setFont(myFont);
        textfield.setEditable(false);
        frame.add(textfield);

        // Initialize buttons
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("×");
        divButton = new JButton("÷");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("\u2190");
        clrButton = new JButton("C");
        squareButton = new JButton("\u221A");
        expButton = new JButton("x²");

        //populating the functionButttons array
        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = squareButton;
        functionButtons[9] = expButton;

        for (int i = 0; i < 10; i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
        }

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
        }
        Color purple = new Color(128, 0, 128); // Custom purple color for the buttons

	     // Applying the color to function buttons
	     for (int i = 0; i < functionButtons.length; i++) {
	         functionButtons[i].setBackground(purple);
	         functionButtons[i].setForeground(Color.WHITE); 
	     }
	
	     // Apply to number buttons
	     for (int i = 0; i < numberButtons.length; i++) {
	         numberButtons[i].setBackground(purple);
	         numberButtons[i].setForeground(Color.WHITE);
	     }
	     
	     
        panel = new JPanel();
        panel.setBounds(30, 100, 330, 400);
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(Color.black);
        // Adding the buttons to panel
        panel.add(clrButton);
        panel.add(delButton);
        panel.add(squareButton);
        panel.add(expButton);
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(divButton);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(mulButton);
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(subButton);
        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(addButton);

        frame.add(panel);
        frame.setVisible(true);
    }

	public static void main(String[]args){
		CalculatorApp cal =new CalculatorApp(); 
		
	}

    //adding functionality to the calculator 
    public void actionPerformed(ActionEvent e) {
    	
    	
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textfield.setText(textfield.getText().concat(String.valueOf(i)));
            }
        }
        
        if (e.getSource() == decButton) {
            textfield.setText(textfield.getText().concat("."));
        }
        //after the user has selected a certain arithmetic operator, the textfield clears 
        if (e.getSource() == subButton) {
            num1 = Double.parseDouble(textfield.getText());
            operator = '-';
            textfield.setText("");
        }

        if (e.getSource() == mulButton) {
            num1 = Double.parseDouble(textfield.getText());
            operator = '*';
            textfield.setText("");
        }

        if (e.getSource() == divButton) {
            num1 = Double.parseDouble(textfield.getText());
            operator = '/';
            textfield.setText("");
        }
        //switch case for calculating the results of a given value
        if (e.getSource() == equButton) {
            num2 = Double.parseDouble(textfield.getText());

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    result = num1 / num2;
                    break;
            }

            textfield.setText(String.valueOf(result));
            num1 = result;
        }
        //clear button
        if (e.getSource() == clrButton) {
            textfield.setText("");
        }
        //delete button
        if (e.getSource() == delButton) {
            String string = textfield.getText();
            if (!string.isEmpty()) {
                textfield.setText(string.substring(0, string.length() - 1));
            }
        }
        //square root
        if (e.getSource() == squareButton) {
            double value = Double.parseDouble(textfield.getText());
            result = Math.sqrt(value);
            textfield.setText(String.valueOf(result));
            num1 = result;
        }
        //exponent
        if (e.getSource() == expButton) {
            double value = Double.parseDouble(textfield.getText());
            result = Math.pow(value, 2);
            textfield.setText(String.valueOf(result));
            num1 = result;
        }
    }
}