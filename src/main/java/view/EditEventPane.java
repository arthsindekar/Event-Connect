package view;

import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import javax.swing.*;

import controller.Features;
import model.Event;
import model.Review;

public class EditEventPane extends JDialog {

  private JPanel reviewPanel;
  private Features controller;
  public EditEventPane(Event event, Features controller,EventConnectView eventConnectView,
                       boolean readOnly) {
    this.controller = controller;


    setTitle("Edit Event: " + event.getEventName());
    setModal(true);
    setSize(500, 500);
    setLocationRelativeTo(null);

    JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

    JTextField nameField = new JTextField(event.getEventName());
    JTextArea descriptionField;
    JTextArea typeField = new JTextArea(event.getEventType());
    JTextField venueNameField = new JTextField(event.getVenue().getName());
    venueNameField.setEditable(false); // make it read-only
    venueNameField.setToolTipText("You cannot edit venue because audience might loose tickets.");
    JTextField totalTicketsField = new JTextField(String.valueOf(event.getTotalTickets()));
    totalTicketsField.setEditable(false); // make it read-only
    totalTicketsField.setToolTipText("You cannot edit tickets because audience might loose tickets.");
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

    descriptionField = new JTextArea(event.getEventDescription(), 6, 20); // more rows
    descriptionField.setLineWrap(true);
    descriptionField.setWrapStyleWord(true);

    JScrollPane scrollPane = new JScrollPane(descriptionField);
    scrollPane.setPreferredSize(new Dimension(300, 120)); // wider and taller
    panel.add(new JLabel("Description:"));
    panel.add(scrollPane);
    panel.add(new JLabel("Type:"));
    panel.add(typeField);
    panel.add(new JLabel("Start Time:"));
    panel.add(startSpinner);
    panel.add(new JLabel("End Time:"));
    panel.add(endSpinner);
    panel.add(new JLabel("Is Active:"));
    panel.add(activeCheck);
    panel.add(new JLabel("Total Tickets:"));
    panel.add(totalTicketsField);
    panel.add(new JLabel("Venue"));
    panel.add(venueNameField);

    JButton saveBtn = new JButton("Save Changes");
    JButton showReviewsBtn = new JButton("Show Reviews");
    LocalDateTime newEnd = ((Date) endSpinner.getValue()).toInstant()
            .atZone(ZoneId.systemDefault()).toLocalDateTime();
    saveBtn.setEnabled(!readOnly || LocalDateTime.now().isAfter(newEnd));
    nameField.setEditable(!readOnly || LocalDateTime.now().isAfter(newEnd));
    descriptionField.setEditable(!readOnly || LocalDateTime.now().isAfter(newEnd));
    typeField.setEditable(!readOnly || LocalDateTime.now().isAfter(newEnd));
    startSpinner.setEnabled(!readOnly || LocalDateTime.now().isAfter(newEnd));
    endSpinner.setEnabled(!readOnly || LocalDateTime.now().isAfter(newEnd));
    activeCheck.setEnabled(!readOnly || LocalDateTime.now().isAfter(newEnd));


    if (readOnly || LocalDateTime.now().isAfter(newEnd)) {
      nameField.setToolTipText("This field is read-only");
      descriptionField.setToolTipText("This field is read-only");
      typeField.setToolTipText("This field is read-only");
      activeCheck.setToolTipText("This field is read-only");
      startSpinner.setToolTipText("This field is read-only");
      endSpinner.setToolTipText("This field is read-only");
      venueNameField.setToolTipText("This field is read-only");
      activeCheck.setToolTipText("This field is read-only");
      totalTicketsField.setToolTipText("This field is read-only");
      venueNameField.setToolTipText("This field is read-only");
    }
    saveButton(event, controller, eventConnectView, saveBtn, nameField, descriptionField,
            typeField, activeCheck, startSpinner, newEnd);

    JPanel bottomButtonPanel = new JPanel();
    bottomButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
    bottomButtonPanel.add(saveBtn);
    bottomButtonPanel.add(showReviewsBtn);

    add(panel, BorderLayout.CENTER);
    add(bottomButtonPanel, BorderLayout.SOUTH);
    showReviewsBtn.addActionListener(e -> showReviewsForEvent(event));

    setVisible(true);
  }

  private void showReviewsForEvent(Event event) {

    List<Review> reviews = controller.getReviewsForEvent(event);
    JPanel reviewContentPanel = new JPanel();
    reviewContentPanel.setLayout(new BoxLayout(reviewContentPanel, BoxLayout.Y_AXIS));
    reviewContentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    if (reviews.isEmpty()) {
      reviewContentPanel.add(new JLabel("No reviews available."));
    } else {
      for (Review r : reviews) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        card.add(new JLabel("Title: " + r.getTitle()));
        card.add(new JLabel("Description: " + r.getContent()));
        card.add(new JLabel("Rating: " + r.getRating()));
        card.add(new JLabel("By: " + r.getUser().getUsername()));

        reviewContentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        reviewContentPanel.add(card);
      }
    }

    JScrollPane scrollPane = new JScrollPane(reviewContentPanel);
    scrollPane.setPreferredSize(new Dimension(500, 400));

    JDialog reviewDialog = new JDialog(this, "Reviews for: " + event.getEventName(), true);
    reviewDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    reviewDialog.getContentPane().add(scrollPane);
    reviewDialog.pack();
    reviewDialog.setLocationRelativeTo(this);
    reviewDialog.setVisible(true);
    }

  private void saveButton(Event event, Features controller, EventConnectView eventConnectView,
                          JButton saveBtn, JTextField nameField, JTextArea descriptionField,
                          JTextArea typeField, JCheckBox activeCheck, JSpinner startSpinner,
                          LocalDateTime newEnd) {
    saveBtn.addActionListener(e -> {
      String newName = nameField.getText();
      String newDescription = descriptionField.getText();
      String newType = typeField.getText();
      boolean newActive = activeCheck.isSelected();
      LocalDateTime newStart = ((Date) startSpinner.getValue()).toInstant()
              .atZone(ZoneId.systemDefault()).toLocalDateTime();
      int eventId = event.getEventID();
      event.setEventID(eventId);
      if (!newName.equals(event.getEventName())) {
        event.setEventName(newName); // update local copy
      }

      if (!newDescription.equals(event.getEventDescription())) {
        event.setEventDescription(newDescription);
      }
      if (!newType.equals(event.getEventType())) {
        event.setEventType(newType);
      }
      if(newActive != event.isActive()) {
        event.setActive(newActive);
      }
      if (!newStart.equals(event.getEventStart())) {
        event.setEventStart(newStart);
      }
      if (!newEnd.equals(event.getEventEnd())) {
        event.setEventEnd(newEnd);
      }
      try {
        controller.updateEvent(event);
        eventConnectView.outputResponse("Event updated");
      } catch (SQLException ex) {
        eventConnectView.outputResponse(ex.getMessage() + "\n" + ex.getErrorCode());
      }
      eventConnectView.refreshEventOrganiser(controller);
      dispose();
    });
  }
}
