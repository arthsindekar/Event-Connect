package view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

import controller.Features;
import model.CreditCard;
import model.Review;
import model.User;

public class AddCreditCardDialog extends JDialog {

  public AddCreditCardDialog(JDialog owner, Features features, User user) {
    setSize(400, 300);
    //setPreferredSize(new Dimension(400, 450));
    setLayout(new BorderLayout());
    AddCreditCardPanel addCreditCardPanel = new AddCreditCardPanel();
    setTitle("Add Credit Card");
    add(addCreditCardPanel, BorderLayout.CENTER);
    JButton saveButton = new JButton("Save");
    saveButton.setBackground(new Color(0, 150, 255));
    saveButton.setFocusPainted(false);
    JButton cancelButton = new JButton("Cancel");
    cancelButton.setBackground(new Color(255, 255, 255));
    cancelButton.setFocusPainted(false);
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel, BorderLayout.SOUTH);
    int x = owner.getX() + (owner.getWidth() - getWidth()) / 2;
    // Set the y-coordinate to align the top of the dialog with the top of the parent
    int y = owner.getY() + owner.getHeight() - getHeight();
    setLocation(x, y);
    saveButton.addActionListener(e -> {
      CreditCard creditCard = addCreditCardPanel.getCreditCardDetails();
      if (creditCard == null) {
        return;
      }
      features.addCreditCard(creditCard, user);
      owner.repaint();
      owner.revalidate();
      dispose();
    });
    pack();
  }
}
