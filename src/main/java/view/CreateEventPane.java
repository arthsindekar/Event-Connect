package view;

import javax.swing.*;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


import controller.Features;
import model.EventOrganizer;
import model.Venue;
import model.Event;

public class CreateEventPane extends JDialog {

  public CreateEventPane(Features controller,EventOrganizer currentOrganizer,
                         EventConnectView eventConnectView) {

    setTitle("Create New Event");
    setModal(true);
    setSize(450, 500);
    setLocationRelativeTo(null);

    JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

    JTextField nameField = new JTextField();
    JTextArea descriptionArea = new JTextArea();
    JTextField typeField = new JTextField();

    // Start/End DateTime Spinners
    SpinnerDateModel startModel = new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE);
    SpinnerDateModel endModel = new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE);
    JSpinner startSpinner = new JSpinner(startModel);
    JSpinner endSpinner = new JSpinner(endModel);
    startSpinner.setEditor(new JSpinner.DateEditor(startSpinner, "yyyy-MM-dd HH:mm"));
    endSpinner.setEditor(new JSpinner.DateEditor(endSpinner, "yyyy-MM-dd HH:mm"));

    JCheckBox activeCheck = new JCheckBox("Active", true);

    // Dropdown for Venue
    JComboBox<Venue> venueComboBox = new JComboBox<>();

    List<Venue> venueList;
    venueList = controller.getVenueList();
    Venue defaultVenue = new Venue();
    defaultVenue.setName("Default Venue");
    venueList.add(defaultVenue);
    for (Venue v : venueList) {
      venueComboBox.addItem(v);
    }

    JRadioButton onlineButton = new JRadioButton("Online");
    JRadioButton offlineButton = new JRadioButton("Offline");
    ButtonGroup modeGroup = new ButtonGroup();
    modeGroup.add(onlineButton);
    modeGroup.add(offlineButton);
    JSpinner totalTicketsField = new JSpinner(new SpinnerNumberModel(1, 0, 1000, 1));
    JSpinner numPerformersField = new JSpinner(new SpinnerNumberModel(1, 0, 1000, 1));
    JButton seatButton = new JButton("Add Seats");

    // Add all to panel
    panel.add(new JLabel("Event Name:"));
    panel.add(nameField);
    panel.add(new JLabel("Description:"));
    panel.add(new JScrollPane(descriptionArea));
    panel.add(new JLabel("Type:"));
    panel.add(typeField);
    panel.add(new JLabel("Start Date & Time:"));
    panel.add(startSpinner);
    panel.add(new JLabel("End Date & Time:"));
    panel.add(endSpinner);
    panel.add(new JLabel("Venue:"));
    panel.add(venueComboBox);
    panel.add(new JLabel("Mode:"));
    JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    modePanel.add(onlineButton);
    modePanel.add(offlineButton);
    panel.add(modePanel);
    panel.add(new JLabel("Total Tickets:"));
    panel.add(totalTicketsField);
    panel.add(new JLabel("Number of Performers:"));
    panel.add(numPerformersField);
    panel.add(new JLabel("Is Active:"));
    panel.add(activeCheck);



    JButton createBtn = new JButton("Save Event");

    createBtn(controller, currentOrganizer, createBtn, nameField, descriptionArea, typeField,
            startSpinner, endSpinner, venueComboBox, onlineButton, offlineButton,
            totalTicketsField, numPerformersField, activeCheck,eventConnectView);


    add(panel, BorderLayout.CENTER);
    add(createBtn, BorderLayout.SOUTH);
    setVisible(true);
  }

  private void createBtn(Features controller, EventOrganizer currentOrganizer, JButton createBtn,
                         JTextField nameField, JTextArea descriptionArea, JTextField typeField,
                         JSpinner startSpinner, JSpinner endSpinner,
                         JComboBox<Venue> venueComboBox,
                         JRadioButton onlineButton, JRadioButton offlineButton,
                         JSpinner totalTicketsField, JSpinner numPerformersField,
                         JCheckBox activeCheck,EventConnectView eventConnectView) {
    createBtn.addActionListener(e -> {
      try {
        String name = nameField.getText().trim();
        String desc = descriptionArea.getText().trim();
        String type = typeField.getText().trim();
        LocalDateTime start = ((Date) startSpinner.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime end = ((Date) endSpinner.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        Venue venue = (Venue) venueComboBox.getSelectedItem();
        String mode;
        if (onlineButton.isSelected()) {
          mode = "Online";
        } else if (offlineButton.isSelected()) {
          mode = "Offline";
        } else {
          throw new IllegalArgumentException("Please select a mode: Online or Offline.");
        }
        int totalTickets = (Integer) totalTicketsField.getValue();
        int numPerformers = (Integer) numPerformersField.getValue();

        boolean isActive = activeCheck.isSelected();

        // Assuming eventID is auto-generated or not required for now
        Event event = new Event(0, name, desc, type, start, end, isActive, venue,
                mode, currentOrganizer, totalTickets, numPerformers);

        controller.addEvent(event);

        eventConnectView.refreshEventOrganiser(controller);// callback to controller
        dispose();

      } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error: " +
                ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
      }


    });
  }
}
