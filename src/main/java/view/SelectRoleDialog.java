package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Review;

public class SelectRoleDialog extends JDialog {

  private JComboBox<String> roleComboBox;
  private JButton okButton;

  public SelectRoleDialog(JFrame owner) {
    setSize(400, 300);
    //setPreferredSize(new Dimension(400, 450));
    setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    gbc.gridx = 0;
    gbc.gridy = 0;
    add(new JLabel("Role:"), gbc);

    gbc.gridx = 1;
    String[] roles = {"Audience", "Event Organizer", "Performer", "Vendor", "Admin"};
    roleComboBox = new JComboBox<>(roles);
    add(roleComboBox, gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = 2;
    okButton = new JButton("OK");
    okButton.setBackground(new Color(0, 150, 255));
    okButton.setFocusPainted(false);
    add(okButton, gbc);

    okButton.addActionListener(e -> {((EventConnectViewImpl) owner)
            .traverseToRoleRegistration(roles[roleComboBox.getSelectedIndex()]);
    dispose();});
    setLocationRelativeTo(owner);
    pack();
  }

}
