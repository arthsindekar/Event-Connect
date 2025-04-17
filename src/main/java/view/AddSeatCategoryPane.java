package view;

import java.awt.*;

import javax.swing.*;

import controller.Features;



public class AddSeatCategoryPane extends JDialog {
  public AddSeatCategoryPane(Features controller,EventConnectView eventConnectView) {
    setTitle("Add Seat Category");
    setModal(true);
    setSize(300, 150);
    setLocationRelativeTo(null);

    JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
    JTextField categoryField = new JTextField();

    panel.add(new JLabel("Category Name:"));
    panel.add(categoryField);

    JButton saveButton = new JButton("Add");
    saveButton.addActionListener(e -> {
      String category = categoryField.getText().trim();
      if (!category.isEmpty()) {
        controller.addSeatCategory(category);
        dispose();
      } else {
        JOptionPane.showMessageDialog(this, "Category cannot be empty");
      }
      eventConnectView.refreshEventOrganiser(controller);
      dispose();
    });

    add(panel, BorderLayout.CENTER);
    add(saveButton, BorderLayout.SOUTH);
    setVisible(true);
  }
}
