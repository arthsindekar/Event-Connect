package view;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserRegistrationPanel extends JPanel {
  JTextField usernameField;
  JTextField firstnameField;
  JTextField lastnameField;
  JPasswordField passwordField;
  JTextField emailField;
  JTextField mobileField;
  JComboBox<String> cityComboBox;
  JComboBox<String> stateComboBox;
  JButton submitButton;
  JButton loginButton;
  GridBagConstraints gbc;

  public UserRegistrationPanel() {
    setLayout(new GridBagLayout());
    gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // Username
    gbc.gridx = 0;
    gbc.gridy = 0;
    add(new JLabel("Username:"), gbc);
    gbc.gridx = 1;
    usernameField = new JTextField(20);
    add(usernameField, gbc);

    // First Name
    gbc.gridx = 0;
    gbc.gridy = 1;
    add(new JLabel("First Name:"), gbc);
    gbc.gridx = 1;
    firstnameField = new JTextField(20);
    add(firstnameField, gbc);

    // Last Name
    gbc.gridx = 0;
    gbc.gridy = 2;
    add(new JLabel("Last Name:"), gbc);
    gbc.gridx = 1;
    lastnameField = new JTextField(20);
    add(lastnameField, gbc);

    // Password
    gbc.gridx = 0;
    gbc.gridy = 3;
    add(new JLabel("Password:"), gbc);
    gbc.gridx = 1;
    passwordField = new JPasswordField(20);
    add(passwordField, gbc);

    // Email ID
    gbc.gridx = 0;
    gbc.gridy = 4;
    add(new JLabel("Email ID:"), gbc);
    gbc.gridx = 1;
    emailField = new JTextField(20);
    add(emailField, gbc);

    // Mobile Number
    gbc.gridx = 0;
    gbc.gridy = 5;
    add(new JLabel("Mobile Number:"), gbc);
    gbc.gridx = 1;
    mobileField = new JTextField(10);
    add(mobileField, gbc);

    // City Name
    gbc.gridx = 0;
    gbc.gridy = 6;
    add(new JLabel("City:"), gbc);
    gbc.gridx = 1;
    String[] cities = {"New York", "Los Angeles", "Chicago", "Houston", "Phoenix"};
    cityComboBox = new JComboBox<>(cities);
    add(cityComboBox, gbc);

    // State Initial
    gbc.gridx = 0;
    gbc.gridy = 7;
    add(new JLabel("State:"), gbc);
    gbc.gridx = 1;
    String[] states = {"NY", "CA", "IL", "TX", "AZ"};
    stateComboBox = new JComboBox<>(states);
    add(stateComboBox, gbc);

    // Submit Button
    gbc.gridx = 0;
    gbc.gridy = 8;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    submitButton = new JButton("Submit");
    submitButton.setBackground(new Color(0, 150, 255));
    submitButton.setFocusPainted(false);
    add(submitButton, gbc);

  }

}
