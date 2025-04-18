package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controller.Features;
import model.Event;
import model.User;

public class ChooseSeatDialog extends JDialog {

  public ChooseSeatDialog(JDialog owner, Event event, User user, Features features) {
    setSize(600, 300);
    //setPreferredSize(new Dimension(400, 450));
    setLayout(new BorderLayout());
    int x = owner.getX() + (owner.getWidth() - getWidth()) / 2;
    // Set the y-coordinate to align the top of the dialog with the top of the parent
    int y = owner.getY();
    setLocation(x, y);
    ChooseSeatsPanel chooseSeatsPanel = new ChooseSeatsPanel(event, features);
    chooseSeatsPanel.setEnabled(true);
    setTitle("Choose Seats");
    JScrollPane chooseSeatsScrollPane = new JScrollPane(chooseSeatsPanel);
    chooseSeatsScrollPane.setPreferredSize(new Dimension(600, 600));
    chooseSeatsScrollPane.setMaximumSize(new Dimension(600, 600));
    add(chooseSeatsScrollPane, BorderLayout.CENTER);
    JButton saveButton = new JButton("Save");
    saveButton.setBackground(new Color(0, 150, 255));
    saveButton.setFocusPainted(false);
    JButton cancelButton = new JButton("Cancel");
    cancelButton.setBackground(new Color(255, 255, 255));
    cancelButton.setFocusPainted(false);
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    saveButton.addActionListener(e -> {
      features.reserveTickets(event, chooseSeatsPanel.getSelectedSeats());
      PaymentDialog paymentDialog = new PaymentDialog(this, event, user, features,
              chooseSeatsPanel.getSelectedSeats());
      paymentDialog.setVisible(true);
      dispose();
    });
    cancelButton.addActionListener(e -> dispose());
    add(buttonPanel, BorderLayout.SOUTH);
    pack();
  }
}
