package view;

import java.awt.Color;
import java.awt.GridBagConstraints;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import controller.Features;

public class VendorRegistrationPanel extends UserRegistrationPanel {

  private JComboBox<String> vendorTypeComboBox;
  private JTextField rateTextField;

  public VendorRegistrationPanel(EventConnectViewImpl eventConnectView, Features features) {
    super();
    remove(submitButton);
    gbc.gridwidth = 1;
    add(new JLabel("Vendor Type:"), gbc);
    gbc.gridx = 1;
    String[] vendorTypes = {"Food", "Electrical Equipment", "Gifts", "Lights"};
    vendorTypeComboBox = new JComboBox<>(vendorTypes);
    add(vendorTypeComboBox, gbc);

    gbc.gridx = 0;
    gbc.gridy = 9;
    add(new JLabel("Rate:"), gbc);
    gbc.gridx = 1;
    rateTextField = new JTextField(10);
    add(rateTextField, gbc);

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
      String vendorType = (String) vendorTypeComboBox.getSelectedItem();
      Integer rate = Integer.valueOf(rateTextField.getText());
      features.createUser(username, firstname, lastname, password, email, mobile,
              "Vendor", null, null, city, state, null,
              null, null, vendorType, rate);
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
