import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistrationForm extends JFrame implements ActionListener {

    // Components
    JTextField txtName;
    JRadioButton male, female;
    JComboBox<String> departmentBox;
    JButton submitButton;

    JLabel resultLabel;

    public StudentRegistrationForm() {

        // Frame Settings
        setTitle("Student Registration Form");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        // Name
        panel.add(new JLabel("Name:"));
        txtName = new JTextField();
        panel.add(txtName);

        // Gender
        panel.add(new JLabel("Gender:"));

        JPanel genderPanel = new JPanel();

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        genderPanel.add(male);
        genderPanel.add(female);

        panel.add(genderPanel);

        // Department
        panel.add(new JLabel("Department:"));

        String departments[] = {"Computer Science", "IT", "Software Engineering", "Information Systems"};

        departmentBox = new JComboBox<>(departments);

        panel.add(departmentBox);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        panel.add(submitButton);

        // Result Label
        resultLabel = new JLabel("");
        panel.add(resultLabel);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = txtName.getText();

        String gender = "";

        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }

        String department = departmentBox.getSelectedItem().toString();

        resultLabel.setText(
                "Name: " + name +
                ", Gender: " + gender +
                ", Dept: " + department
        );
    }

    public static void main(String[] args) {
        new StudentRegistrationForm();
    }
}

Case 2:
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField display;

    String firstNumber = "";
    String operator = "";

    public SimpleCalculator() {

        // Frame
        setTitle("Simple Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Display Field
        display = new JTextField();
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        // Panel for Buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        // Buttons
        String buttons[] = {
                "7", "8", "9", "+",
                "4", "5", "6", "-",
                "1", "2", "3", "=",
                "0"
        };

        for (String text : buttons) {

            JButton btn = new JButton(text);
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        // If number clicked
        if (command.matches("[0-9]")) {
            display.setText(display.getText() + command);
        }

        // If + clicked
        else if (command.equals("+")) {
            firstNumber = display.getText();
            operator = "+";
            display.setText("");
        }

        // If - clicked
        else if (command.equals("-")) {
            firstNumber = display.getText();
            operator = "-";
            display.setText("");
        }

        // If = clicked
        else if (command.equals("=")) {

            int num1 = Integer.parseInt(firstNumber);
            int num2 = Integer.parseInt(display.getText());

            int result = 0;

            if (operator.equals("+")) {
                result = num1 + num2;
            }

            else if (operator.equals("-")) {
                result = num1 - num2;
            }

            display.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}

Case 3:
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginSystem extends JFrame implements ActionListener {

    JTextField txtUsername;
    JPasswordField txtPassword;

    JButton loginButton;

    JLabel messageLabel;

    public LoginSystem() {

        // Frame
        setTitle("Login System");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        // Username
        panel.add(new JLabel("Username:"));

        txtUsername = new JTextField();
        panel.add(txtUsername);

        // Password
        panel.add(new JLabel("Password:"));

        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.addActionListener(this);

        panel.add(loginButton);

        // Message Label
        messageLabel = new JLabel("");
        panel.add(messageLabel);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = txtUsername.getText();

        String password = new String(txtPassword.getPassword());

        // Validation
        if (username.equals("admin") && password.equals("1234")) {

            messageLabel.setText("Login Successful");

        } else {

            messageLabel.setText("Invalid Credentials");
        }
    }

    public static void main(String[] args) {
        new LoginSystem();
    }
}