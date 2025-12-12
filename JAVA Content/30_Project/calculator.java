import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculator extends JFrame implements ActionListener {
    // Components
    private JTextField displayField;
    private JButton[] numberButtons;
    private JButton[] operatorButtons;
    private JButton clearButton;
    private JButton equalsButton;

    // Variables
    private double firstNumber;
    private String operator;

    public calculator() {
        // Set up the frame
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLayout(new BorderLayout());

        // Display field
        displayField = new JTextField();
        displayField.setEditable(false);
        add(displayField, BorderLayout.NORTH);

        // Number buttons
        JPanel numberPanel = new JPanel(new GridLayout(4, 3));
        numberButtons = new JButton[10];
        for (int i = 0; i < numberButtons.length; i++) {
            numberButtons[i] = new JButton(Integer.toString(i));
            numberButtons[i].addActionListener(this);
            numberPanel.add(numberButtons[i]);
        }
        // Add the number buttons and clear button to the frame
        add(numberPanel, BorderLayout.CENTER);
        // Clear button
        clearButton = new JButton("C");
        clearButton.addActionListener(this);
        add(clearButton, BorderLayout.SOUTH);

        // Operator buttons
        JPanel operatorPanel = new JPanel(new GridLayout(4, 1));
        operatorButtons = new JButton[4];
        String[] operators = {"+", "-", "*", "/"};
        for (int i = 0; i < operatorButtons.length; i++) {
            operatorButtons[i] = new JButton(operators[i]);
            operatorButtons[i].addActionListener(this);
            operatorPanel.add(operatorButtons[i]);
        }
        // Equals button
        equalsButton = new JButton("=");
        equalsButton.addActionListener(this);
        operatorPanel.add(equalsButton);

        add(operatorPanel, BorderLayout.EAST);

        // Initialize variables
        firstNumber = 0;
        operator = "";

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        // If a number button is clicked
        if (command.matches("\\d")) {
            displayField.setText(displayField.getText() + command);
        }
        // If an operator button is clicked
        else if (command.matches("[+\\-*/]")) {
            firstNumber = Double.parseDouble(displayField.getText());
            operator = command;
            displayField.setText("");
        }
        // If the equals button is clicked
        else if (command.equals("=")) {
            double secondNumber = Double.parseDouble(displayField.getText());
            double result = 0;
            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        displayField.setText("Error");
                    }
                    break;
            }
            displayField.setText(Double.toString(result));
            firstNumber = result;
            operator = "";
        }
        // If the clear button is clicked
        else if (command.equals("C")) {
            displayField.setText("");
            firstNumber = 0;
            operator = "";
        }
    }

    public static void main(String[] args) {
        new calculator();
    }
}