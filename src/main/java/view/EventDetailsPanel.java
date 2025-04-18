package view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import controller.Features;
import model.Event;

public class EventDetailsPanel extends JPanel {

  private GridBagConstraints gbc;

  public EventDetailsPanel(Event event, Features features) {
    setLayout(new GridBagLayout());
    setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    gbc = new GridBagConstraints();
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
    add(titleLabel, gbc);

    // Description
    gbc.gridx = 0;
    gbc.gridy++;
    JTextArea descriptionArea = new JTextArea(event.getEventDescription(), 3, 20);
    descriptionArea.setLineWrap(true);
    descriptionArea.setWrapStyleWord(true);
    descriptionArea.setFont(valueFont);
    descriptionArea.setEditable(false);
    descriptionArea.setBackground(getBackground());
    JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);
    descriptionScrollPane.setMinimumSize(new Dimension(380, 60));
    descriptionScrollPane.setBorder(null);
    add(descriptionScrollPane, gbc);

    // Start DateTime
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel startLabel = new JLabel(event.getEventStart().toString() + " to " + event.getEventEnd().toString());
    startLabel.setFont(valueFont);
    add(startLabel, gbc);

    // Location
    gbc.gridx = 0;
    gbc.gridy++;
    add(new JLabel("Location:"), gbc);
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel locationLabel = new JLabel(event.getVenue().getName());
    locationLabel.setFont(valueFont);
    add(locationLabel, gbc);

    // Organizer
    gbc.gridx = 0;
    gbc.gridy++;
    add(new JLabel("Organizer:"), gbc);
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel organizerLabel = new JLabel(event.getEventOrganizer().getOrganization());
    organizerLabel.setFont(valueFont);
    add(organizerLabel, gbc);

    // Mode
    gbc.gridx = 0;
    gbc.gridy++;
    add(new JLabel("Mode:"), gbc);
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel modeLabel = new JLabel(event.getMode());
    modeLabel.setFont(valueFont);
    add(modeLabel, gbc);

    // Category
    gbc.gridx = 0;
    gbc.gridy++;
    add(new JLabel("Category:"), gbc);
    gbc.gridx = 0;
    gbc.gridy++;
    JLabel categoryLabel = new JLabel(event.getEventType());
    categoryLabel.setFont(valueFont);
    add(categoryLabel, gbc);
  }

  GridBagConstraints getGbc() {
    return gbc;
  }
}
