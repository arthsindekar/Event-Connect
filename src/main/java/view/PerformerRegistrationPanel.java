package view;

import java.awt.Color;
import java.awt.GridBagConstraints;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import controller.Features;

public class PerformerRegistrationPanel extends UserRegistrationPanel {

  private JComboBox performerTypeCombBox;
  private JTextArea descriptionTextArea;

  public PerformerRegistrationPanel(EventConnectViewImpl eventConnectView, Features features) {
    super();
    remove(submitButton);
    gbc.gridwidth = 1;
    add(new JLabel("Category:"), gbc);
    gbc.gridx = 1;
    String[] performerTypes = {"Music", "Sports", "Dance", "Actor"};
    performerTypeCombBox = new JComboBox<>(performerTypes);
    add(performerTypeCombBox, gbc);

    gbc.gridx = 0;
    gbc.gridy = 9;
    add(new JLabel("Description:"), gbc);
    gbc.gridx = 1;
    descriptionTextArea = new JTextArea(3, 10);
    descriptionTextArea.setLineWrap(true);
    descriptionTextArea.setWrapStyleWord(true);
    JScrollPane descriptionScrollPane = new JScrollPane(descriptionTextArea);
    descriptionScrollPane.setBorder(null);
    add(descriptionScrollPane, gbc);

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
      String performerType = (String) performerTypeCombBox.getSelectedItem();
      String description = descriptionTextArea.getText();
      features.createUser(username, firstname, lastname, password, email, mobile,
              "Performer", null, null, city, state, null,
              performerType, description, null, null);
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
