package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Frame;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

import controller.Features;
import model.Event;
import model.Review;
import model.User;

public class AttendedEventDialog extends JDialog {

  public AttendedEventDialog(Frame owner, Event event, User user, Features features) {
    setSize(400, 300);
    setLayout(new BorderLayout());
    int x = owner.getX() + (owner.getWidth() - getWidth()) / 2;
    // Set the y-coordinate to align the top of the dialog with the top of the parent
    int y = owner.getY();
    setLocation(x, y);
    EventDetailsPanel registeredEvent =  new EventDetailsPanel(event, features);
    setTitle("Attended Event");
    JPanel centerPanel = new JPanel(new BorderLayout());
    centerPanel.add(registeredEvent, BorderLayout.CENTER);
    centerPanel.add(registeredEvent);
    add(centerPanel, BorderLayout.CENTER);
    Review userReview = features.getReview(user, event);
    String buttonText = "Add Review";
    if (userReview != null) {
      ReviewPanel reviewPanel = new ReviewPanel(userReview);
      reviewPanel.setEnabled(false);
      centerPanel.add(reviewPanel, BorderLayout.SOUTH);
      buttonText = "Edit Review";
    }
    JButton reviewButton = new JButton(buttonText);
    reviewButton.setBackground(new Color(0, 150, 100));
    reviewButton.setFocusPainted(false);
    JButton deleteButton = new JButton("Delete Review");
    deleteButton.setBackground(new Color(255, 255, 255));
    deleteButton.setFocusPainted(false);
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(reviewButton);
    if (userReview != null) {
      buttonPanel.add(deleteButton);
    }
    reviewButton.addActionListener(e -> {
      ReviewDialog reviewDialog = new ReviewDialog(this, event, user, features);
      reviewDialog.setVisible(true);
    });
    add(buttonPanel, BorderLayout.SOUTH);
    pack();
  }
}
