package view;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.swing.*;

import model.Event;

public class EditEventPane extends JDialog {

  public EditEventPane(Event event) {
    setTitle("Edit Event: " + event.getEventName());
    setModal(true);
    setSize(400, 400);
    setLocationRelativeTo(null);

    JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

    JTextField nameField = new JTextField(event.getEventName());
    JTextArea descriptionField = new JTextArea(event.getEventDescription());
    JTextArea typeField = new JTextArea(event.getEventType());

    // Convert LocalDateTime to Date
    Date startDate = Date.from(event.getEventStart().atZone(ZoneId.systemDefault()).toInstant());
    Date endDate = Date.from(event.getEventEnd().atZone(ZoneId.systemDefault()).toInstant());

    // Create SpinnerDateModels
    SpinnerDateModel startModel = new SpinnerDateModel(startDate, null, null, java.util.Calendar.MINUTE);
    SpinnerDateModel endModel = new SpinnerDateModel(endDate, null, null, java.util.Calendar.MINUTE);

    // Create Spinners
    JSpinner startSpinner = new JSpinner(startModel);
    JSpinner endSpinner = new JSpinner(endModel);

    // Add editor for formatting
    JSpinner.DateEditor startEditor = new JSpinner.DateEditor(startSpinner, "yyyy-MM-dd HH:mm");
    JSpinner.DateEditor endEditor = new JSpinner.DateEditor(endSpinner, "yyyy-MM-dd HH:mm");

    startSpinner.setEditor(startEditor);
    endSpinner.setEditor(endEditor);

    JCheckBox activeCheck = new JCheckBox("Active", event.isActive());

    panel.add(new JLabel("Name:"));
    panel.add(nameField);
    panel.add(new JLabel("Description:"));
    panel.add(new JScrollPane(descriptionField));
    panel.add(new JLabel("Type:"));
    panel.add(typeField);
    panel.add(new JLabel("Start Time:"));
    panel.add(startSpinner);
    panel.add(new JLabel("End Time:"));
    panel.add(endSpinner);
    panel.add(new JLabel("Is Active:"));
    panel.add(activeCheck);

    JButton saveBtn = new JButton("Save Changes");
    saveBtn.addActionListener(e -> {
      LocalDateTime newStart = ((Date) startSpinner.getValue()).toInstant()
              .atZone(ZoneId.systemDefault()).toLocalDateTime();
      LocalDateTime newEnd = ((Date) endSpinner.getValue()).toInstant()
              .atZone(ZoneId.systemDefault()).toLocalDateTime();

      // Use newStart and newEnd here for saving
      // controller.updateEvent(...);
      dispose();
    });

    add(panel, BorderLayout.CENTER);
    add(saveBtn, BorderLayout.SOUTH);

    setVisible(true);
  }
}
