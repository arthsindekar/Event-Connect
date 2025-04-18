package view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.CreditCard;

public class AddCreditCardPanel extends JPanel {

  private JTextField cardNumberTextField;
  private JTextField cardHolderTextField;
  private JTextField expiryDateTextField;
  private JTextField cvvTextField;

  public AddCreditCardPanel() {
    setLayout(new GridBagLayout());
    setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;
    // Card Number
    gbc.gridx = 0;
    gbc.gridy = 0;
    JLabel cardNumberLabel = new JLabel("Card Number: ");
    add(cardNumberLabel, gbc);
    gbc.gridx = 1;
    gbc.gridy = 0;
    cardNumberTextField = new JTextField(20);
    add(cardNumberTextField, gbc);

    // CardHolder Name
    gbc.gridx = 0;
    gbc.gridy = 1;
    JLabel cardHolderLabel = new JLabel("Holder Name: ");
    add(cardHolderLabel, gbc);
    gbc.gridx = 1;
    gbc.gridy = 1;
    cardHolderTextField = new JTextField(20);
    add(cardHolderTextField, gbc);

    // Expiry Date
    gbc.gridx = 0;
    gbc.gridy = 2;
    JLabel expiryDateLabel = new JLabel("Expiry Date: ");
    add(expiryDateLabel, gbc);
    gbc.gridx = 1;
    gbc.gridy = 2;
    expiryDateTextField = new JTextField(6);
    JPanel secondColPanel = new JPanel();
    secondColPanel.add(expiryDateTextField);

    // CVV
    JLabel cvvLabel = new JLabel("CVV: ");
    secondColPanel.add(cvvLabel);
    cvvTextField = new JTextField(4);
    secondColPanel.add(cvvTextField);
    add(secondColPanel, gbc);
  }

  public CreditCard getCreditCardDetails() {
    try {
      long cardNumber = Long.parseLong(cardNumberTextField.getText());
      String holderName = cardHolderTextField.getText();
      LocalDate expiryDate = LocalDate.parse(expiryDateTextField.getText());
      int cvv = Integer.parseInt(cvvTextField.getText());
      CreditCard card = new CreditCard(cardNumber, holderName, expiryDate, cvv);
      return card;
    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(this, e.getMessage(), "Message",
              JOptionPane.INFORMATION_MESSAGE);
      return null;
    }
  }
}
