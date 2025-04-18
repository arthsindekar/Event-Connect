package view;

import java.awt.Color;
import java.awt.GridBagConstraints;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controller.Features;
import model.Audience;
import model.City;
import model.User;

public class AudienceRegistrationPanel extends UserRegistrationPanel {
  private JTextField ageField;
  private JComboBox<String> foodComboBox;

  public AudienceRegistrationPanel(EventConnectViewImpl eventConnectView, Features features) {
    super();
    remove(submitButton);
    gbc.gridwidth = 1;
    add(new JLabel("Age:"), gbc);
    gbc.gridx = 1;
    ageField = new JTextField(10);
    add(ageField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 9;
    add(new JLabel("Food Preference:"), gbc);
    gbc.gridx = 1;
    String[] food = {"Veg", "Non-Veg"};
    foodComboBox = new JComboBox<>(food);
    add(foodComboBox, gbc);

    gbc.gridx = 0;
    gbc.gridy = 10;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    add(submitButton, gbc);

    submitButton.addActionListener(e -> {
      // Retrieve input values
      String username = usernameField.getText();
      String firstname = firstnameField.getText();
      String lastname = lastnameField.getText();
      String password = new String(passwordField.getPassword());
      String email = emailField.getText();
      String mobile = mobileField.getText();
      String city = (String) cityComboBox.getSelectedItem();
      String state = (String) stateComboBox.getSelectedItem();
      int age = Integer.parseInt(ageField.getText());
      String foodPreference = foodComboBox.getSelectedItem().toString();
      features.createUser(username, firstname, lastname, password, email, mobile,
              "Audience", foodPreference, age, city, state, null,
              null, null, null, null);
      eventConnectView.showPanel("Login");
    });

    gbc.gridy = 11;
    loginButton = new JButton("Login");
    loginButton.setBackground(new Color(255, 255, 255));
    loginButton.setFocusPainted(false);
    add(loginButton, gbc);

    loginButton.addActionListener(e -> eventConnectView.showPanel("Login"));
  }
}
