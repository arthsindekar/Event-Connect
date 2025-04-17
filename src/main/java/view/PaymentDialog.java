package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.Features;
import model.CreditCard;
import model.Event;
import model.SeatAllocation;
import model.User;

public class PaymentDialog extends JDialog {

  private int totalPrice = 0;

  public PaymentDialog(JDialog owner, Event event, User user, Features features,
                       Map<String, List<String>> selectedSeats) {
    setSize(400, 300);
    //setPreferredSize(new Dimension(400, 450));
    setLayout(new BorderLayout());
    int x = owner.getX() + (owner.getWidth() - getWidth()) / 2;
    // Set the y-coordinate to align the top of the dialog with the top of the parent
    int y = owner.getY();
    setLocation(x, y);
    JPanel invoicePanel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;
    Font labelFont = new Font("SansSerif", Font.BOLD, 14);
    Font valueFont = new Font("SansSerif", Font.PLAIN, 14);
    Font titleFont = new Font("SansSerif", Font.BOLD, 16);

    // Title
    gbc.gridx = 0;
    gbc.gridy = 0;
    JLabel titleLabel = new JLabel(event.getEventName());
    titleLabel.setFont(titleFont);
    invoicePanel.add(titleLabel, gbc);

    // Start DateTime
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel startLabel = new JLabel(event.getEventStart().toString() + " to " + event.getEventEnd().toString());
    startLabel.setFont(valueFont);
    invoicePanel.add(startLabel, gbc);

    // Location
    gbc.gridx = 0;
    gbc.gridy++;
    invoicePanel.add(new JLabel("Location:"), gbc);
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel locationLabel = new JLabel(event.getVenue().getName());
    locationLabel.setFont(valueFont);
    invoicePanel.add(locationLabel, gbc);

    // Ticket
    gbc.gridx = 0;
    gbc.gridy++;
    invoicePanel.add(new JLabel("Tickets:"), gbc);

    // Seats
    for (String category : selectedSeats.keySet()) {
      gbc.gridx = 0;
      gbc.gridy++;
      gbc.gridy++;
      List<String> seats = selectedSeats.get(category);
      String seatsString = String.join(",", seats);
      if (!seatsString.isEmpty()) {
        JLabel seatsLabel = new JLabel(category + ": " + seatsString);
        seatsLabel.setFont(valueFont);
        invoicePanel.add(seatsLabel, gbc);
      }
      List<SeatAllocation> seatAllocationList = event.getSeatAllocation();
      seatAllocationList.forEach(seatAllocation -> {
        if(seatAllocation.getCategory().equals(category)) {
          totalPrice += seatAllocation.getPrice() * seats.size();
        }
      });
    }

    gbc.gridx = 0;
    gbc.gridy++;
    gbc.gridy++;
    gbc.gridy++;
    JLabel priceLabel = new JLabel("Total Price: $" + totalPrice);
    priceLabel.setFont(labelFont);
    invoicePanel.add(priceLabel, gbc);

    gbc.gridx = 1;
    gbc.gridy = 2;
    JLabel methodLabel = new JLabel("Payment Methods");
    methodLabel.setFont(titleFont);
    invoicePanel.add(priceLabel, gbc);

    List<CreditCard> creditCards = features.getCreditCards(user);
    for (CreditCard creditCard : creditCards) {
      gbc.gridx = 1;
      gbc.gridy++;
      String creditCardString = "XXXX XXXX XXXX " + creditCard.getCardNumber();
      JLabel cardLabel = new JLabel();
    }

    add(invoicePanel, BorderLayout.CENTER);

    setTitle("Make Payment");
    JButton saveButton = new JButton("Pay Now");
    saveButton.setBackground(new Color(0, 150, 255));
    saveButton.setFocusPainted(false);
    JButton cancelButton = new JButton("Cancel");
    cancelButton.setBackground(new Color(255, 255, 255));
    cancelButton.setFocusPainted(false);
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel, BorderLayout.SOUTH);
    pack();
  }
}
