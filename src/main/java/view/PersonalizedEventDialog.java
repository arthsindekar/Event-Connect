package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Frame;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

import controller.Features;
import model.Event;
import model.User;

public class PersonalizedEventDialog extends JDialog {

  public PersonalizedEventDialog(Frame owner, Event event, User user, Features features) {
    setSize(400, 600);
    setPreferredSize(new Dimension(400, 450));
    setLayout(new BorderLayout());
    int x = owner.getX() + (owner.getWidth() - getWidth()) / 2;
    // Set the y-coordinate to align the top of the dialog with the top of the parent
    int y = owner.getY();
    setLocation(x, y);
    EventDetailsPanel personalizedEvent =  new EventDetailsPanel(event, features);
    setTitle("Recommended Event");
    add(personalizedEvent, BorderLayout.CENTER);
    JButton bookButton = new JButton("Book Tickets");
    bookButton.setBackground(new Color(0, 150, 255));
    bookButton.setFocusPainted(false);
    bookButton.addActionListener(e -> {
      ChooseSeatDialog chooseSeatDialog = new ChooseSeatDialog(this, event, user, features);
      chooseSeatDialog.setVisible(true);
      dispose();
    });
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(bookButton);
    add(buttonPanel, BorderLayout.SOUTH);
    pack();
  }
}
