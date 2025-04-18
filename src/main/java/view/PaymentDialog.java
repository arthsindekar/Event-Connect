package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controller.Features;
import model.CreditCard;
import model.Event;
import model.SeatAllocation;
import model.User;

public class PaymentDialog extends JDialog {

  private int totalPrice = 0;
  JDialog owner;
  Event event;
  User user;
  Features features;
  Map<String, List<String>> selectedSeats;
  private JPanel invoicePanel;
  private GridBagConstraints gbc;
  JButton saveButton;
  JButton cancelButton;
  JPanel buttonPanel;
  String seatsString;

  public PaymentDialog(JDialog owner, Event event, User user, Features features,
                       Map<String, List<String>> selectedSeats) {
    this.owner = owner;
    this.event = event;
    this.user = user;
    this.features = features;
    this.selectedSeats = selectedSeats;
    createDialog();
  }

  private void createDialog() {
    List<CreditCard> creditCards = getInvoicePanel();
    buttonPanel = getButtonPanel();
    if (creditCards.isEmpty()) {
      saveButton.setEnabled(false);
      saveButton.setBackground(Color.LIGHT_GRAY);
    }
    add(buttonPanel, BorderLayout.SOUTH);
    pack();
  }

  private List<CreditCard> getInvoicePanel() {
    setSize(600, 300);
    //setPreferredSize(new Dimension(400, 450));
    setLayout(new BorderLayout());
    int x = owner.getX() + (owner.getWidth() - getWidth()) / 2;
    // Set the y-coordinate to align the top of the dialog with the top of the parent
    int y = owner.getY();
    setLocation(x, y);
    invoicePanel = new JPanel(new GridBagLayout());
    gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;
    Font labelFont = new Font("SansSerif", Font.BOLD, 14);
    Font valueFont = new Font("SansSerif", Font.PLAIN, 14);
    Font titleFont = new Font("SansSerif", Font.BOLD, 16);
    Font titleFont2 = new Font("SansSerif", Font.BOLD, 15);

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
      seatsString = String.join(",", seats);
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
    JPanel emptyPanel = new JPanel();
    emptyPanel.setPreferredSize(new Dimension(30, 10));
    invoicePanel.add(emptyPanel, gbc);
    gbc.gridx = 2;
    gbc.gridy = 2;
    JLabel methodLabel = new JLabel("Payment Methods");
    methodLabel.setFont(titleFont2);
    invoicePanel.add(methodLabel, gbc);

    List<CreditCard> creditCards = getCreditCards();
    gbc.gridx = 2;
    gbc.gridy++;
    JButton addCreditCardButton = new JButton("+ Add Card");
    addCreditCardButton.setBackground(new Color(0, 150, 255));
    addCreditCardButton.setFocusPainted(false);
    invoicePanel.add(addCreditCardButton, gbc);

    add(invoicePanel, BorderLayout.CENTER);

    addCreditCardButton.addActionListener(e -> {
      AddCreditCardDialog addCreditCardDialog = new AddCreditCardDialog(this, features, user);
      addCreditCardDialog.setVisible(true);
    });
    setTitle("Make Payment");
    return creditCards;
  }

  private List<CreditCard> getCreditCards() {
    Font valueFont = new Font("SansSerif", Font.PLAIN, 14);
    List<CreditCard> creditCards = features.getCreditCards(user);
    gbc.gridy = 2;
    for (CreditCard creditCard : creditCards) {
      gbc.gridx = 2;
      gbc.gridy++;
      String creditCardString = "XXXX XXXX XXXX " + creditCard.getCardNumber() % 10000;
      JLabel cardLabel = new JLabel(creditCardString);
      cardLabel.setFont(valueFont);
      invoicePanel.add(cardLabel, gbc);
    }
    return creditCards;
  }

  private JPanel getButtonPanel() {
    saveButton = new JButton("Pay Now");
    saveButton.setBackground(new Color(0, 150, 255));
    saveButton.setFocusPainted(false);
    cancelButton = new JButton("Cancel");
    cancelButton.setBackground(new Color(255, 255, 255));
    cancelButton.setFocusPainted(false);
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    saveButton.addActionListener(e -> {
      features.generateInvoice(event, user, selectedSeats, features.getCreditCards(user).get(0));
      JButton okButton = new JButton("Download Tickets");
      okButton.setBackground(new Color(0, 150, 255));
      okButton.setFocusPainted(false);

      Object[] options = {okButton};
      JOptionPane optionPane = new JOptionPane(new JLabel("Payment Successful !!!"),
              JOptionPane.PLAIN_MESSAGE, JOptionPane.DEFAULT_OPTION, null, options, options[0]);
      JDialog dialog = optionPane.createDialog(this, "Success Message");
      okButton.addActionListener(e1 -> {
        try {
          features.downloadTickets(event.getEventName(), event.getEventStart(), event.getEventEnd(),
                  seatsString, totalPrice);
          dialog.dispose();

        } catch (IOException ex) {
          JOptionPane.showMessageDialog(this, ex.getMessage(), "Message",
                  JOptionPane.INFORMATION_MESSAGE);
        }
      });
      dialog.setVisible(true);
      dialog.pack();
      features.audiencePageRefresh(user, features);
      dispose();
    });
    cancelButton.addActionListener(e -> {
      features.cancelPayment(event, selectedSeats);
      dispose();
    });
    addWindowListener(new WindowAdapter()
    {
      @Override
      public void windowClosing(WindowEvent e)
      {
        features.cancelPayment(event, selectedSeats);
        e.getWindow().dispose();
      }
    });
    return buttonPanel;
  }

  @Override
  public void repaint() {
    super.repaint();
    remove(invoicePanel);
    remove(buttonPanel);
    createDialog();
  }
}
