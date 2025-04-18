package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controller.Features;
import model.Event;
import model.SeatAllocation;
import model.Ticket;
import model.User;

public class RegisteredEventDialog extends JDialog {

  public RegisteredEventDialog(Frame owner, Event event, Features features, User user) {
    setSize(400, 600);
    setPreferredSize(new Dimension(400, 500));
    setLayout(new BorderLayout());
    setLocationRelativeTo(owner);
    EventDetailsPanel registeredEvent =  new EventDetailsPanel(event, features);
    GridBagConstraints gbc = registeredEvent.getGbc();
    Font labelFont = new Font("SansSerif", Font.BOLD, 14);
    Font valueFont = new Font("SansSerif", Font.PLAIN, 14);
    gbc.gridx = 0;
    gbc.gridy++;
    gbc.gridy++;
    JLabel seatListLabel = new JLabel("Seats:");
    seatListLabel.setFont(labelFont);
    registeredEvent.add(seatListLabel, gbc);
    List<Ticket> tickets = features.getTicketsForEvent(event, user);
    List<String> seatList = new ArrayList<>();
    tickets.forEach(ticket -> seatList.add(ticket.getSeatNumber()));
    String seatListString = String.join(",", seatList);
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel seatListStringLabel = new JLabel(seatListString);
    seatListStringLabel.setFont(valueFont);
    registeredEvent.add(seatListStringLabel, gbc);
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
    downloadButton.addActionListener(e -> {
      try {
        features.downloadTickets(event.getEventName(), event.getEventStart(), event.getEventEnd(),
                seatListString, 0);
        dispose();
      } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Message",
                JOptionPane.INFORMATION_MESSAGE);
      }
    });

    cancelButton.addActionListener(e -> {
      features.cancelTicket(tickets.get(0).getOrderId());
      JOptionPane.showMessageDialog(this, "Tickets canceled successfully");
      features.audiencePageRefresh(user, features);
      dispose();
    });
    pack();
  }
}
