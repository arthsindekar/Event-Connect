package view;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.Features;
import model.User;

public class LoginPanel extends JPanel {
  private JTextField usernameField;
  private JPasswordField passwordField;
  private JComboBox<String> roleComboBox;
  private JButton loginButton;
  private JButton registerButton;

  public LoginPanel(EventConnectViewImpl owner, Features features) {
    setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // Username Label and Field
    gbc.gridx = 0;
    gbc.gridy = 0;
    add(new JLabel("Username:"), gbc);

    gbc.gridx = 1;
    usernameField = new JTextField(20);
    add(usernameField, gbc);

    // Password Label and Field
    gbc.gridx = 0;
    gbc.gridy = 1;
    add(new JLabel("Password:"), gbc);

    gbc.gridx = 1;
    passwordField = new JPasswordField(20);
    add(passwordField, gbc);

    // Role Label and ComboBox
    gbc.gridx = 0;
    gbc.gridy = 2;
    add(new JLabel("Role:"), gbc);

    gbc.gridx = 1;
    String[] roles = {"Audience", "Event Organizer", "Performer", "Vendor", "Admin"};
    roleComboBox = new JComboBox<>(roles);
    add(roleComboBox, gbc);

    // Login Button
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    loginButton = new JButton("Login");
    loginButton.setBackground(new Color(0, 150, 255));
    loginButton.setFocusPainted(false);
    add(loginButton, gbc);
    gbc.gridy = 4;
    registerButton = new JButton("Sign Up");
    registerButton.setBackground(new Color(255, 255, 255));
    registerButton.setFocusPainted(false);
    add(registerButton, gbc);

    // Action Listener for Login Button
    loginButton.addActionListener(e -> {
      // Retrieve input values
      String username = usernameField.getText();
      String password = new String(passwordField.getPassword());
      String role = (String) roleComboBox.getSelectedItem();
      User user = features.loginUser(username, password, role);
      if(user != null) {
        owner.traverseToHomepage(role, user, features);
      }
      else {
        JOptionPane.showMessageDialog(owner, "Invalid username or password");
      }
    });

    registerButton.addActionListener(e ->  {
      SelectRoleDialog selectRoleDialog = new SelectRoleDialog(owner);
      selectRoleDialog.setVisible(true);
    });
  }
}