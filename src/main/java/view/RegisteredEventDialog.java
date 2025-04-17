package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

import controller.Features;
import model.Event;

public class RegisteredEventDialog extends JDialog {

  public RegisteredEventDialog(Frame owner, Event event, Features features) {
    setSize(400, 600);
    setPreferredSize(new Dimension(400, 450));
    setLayout(new BorderLayout());
    setLocationRelativeTo(owner);
    EventDetailsPanel registeredEvent =  new EventDetailsPanel(event, features);
    setTitle("Registered Event");
    add(registeredEvent, BorderLayout.CENTER);
    JButton downloadButton = new JButton("Download Tickets");
    downloadButton.setBackground(new Color(0, 150, 255));
    downloadButton.setFocusPainted(false);
    JButton cancelButton = new JButton("Cancel Ticket");
    cancelButton.setBackground(new Color(255, 100, 0));
    cancelButton.setFocusPainted(false);
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(downloadButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel, BorderLayout.SOUTH);
    pack();
  }
}
