package view;

import java.awt.Color;
import java.awt.GridBagConstraints;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controller.Features;

public class EventOrganizerRegistrationPanel extends UserRegistrationPanel {

  private JTextField nameField;

  public EventOrganizerRegistrationPanel(EventConnectViewImpl eventConnectView, Features features) {
    super();
    remove(submitButton);
    gbc.gridwidth = 1;
    add(new JLabel("Organization:"), gbc);
    gbc.gridx = 1;
    nameField = new JTextField(10);
    add(nameField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 9;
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
      String organization = nameField.getText();
      features.createUser(username, firstname, lastname, password, email, mobile,
              "Event Organizer", null, null, city, state, organization,
              null, null, null, null);
      eventConnectView.showPanel("Login");
    });

    gbc.gridy = 10;
    loginButton = new JButton("Login");
    loginButton.setBackground(new Color(255, 255, 255));
    loginButton.setFocusPainted(false);
    add(loginButton, gbc);
    loginButton.addActionListener(e -> eventConnectView.showPanel("Login"));
  }
}
