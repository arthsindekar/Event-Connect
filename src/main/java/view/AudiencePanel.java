package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controller.Features;
import model.Event;
import model.User;

public class AudiencePanel extends JPanel {

  public AudiencePanel(User user, Features features, JFrame frame) {
    setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();

    JLabel label = new JLabel("Hi " + user.getFirstName() + " " + user.getLastName() + "!");
    c.fill = GridBagConstraints.HORIZONTAL;
    c.gridx = 0;
    c.gridy = 0;
    c.weightx = 1.0;
    c.weighty = 0.0;
    add(label, c);
    JPanel registeredEventsPanel = new JPanel();
    registeredEventsPanel.setBorder(BorderFactory.createTitledBorder("Registered Events"));
    List<Event> registeredEvents = features.getRegisteredEvents(user);
    for (Event event : registeredEvents) {
      JButton eventButton = new JButton("<html>" + event.getEventName() + "<br/><br/>"
              + event.getEventStart().toString() + "<br/><br/>" + event.getVenue().getName() + "</html>");
      eventButton.setBackground(Color.WHITE);
      eventButton.setFocusPainted(false);
      eventButton.setMinimumSize(new Dimension(200, 100));
      eventButton.setPreferredSize(new Dimension(200, 100));
      eventButton.setMaximumSize(new Dimension(200, 100));
      eventButton.addActionListener(e -> {
        RegisteredEventDialog registeredEventDialog = new RegisteredEventDialog(frame, event,
                features, user);
      registeredEventDialog.setVisible(true);});
      registeredEventsPanel.add(eventButton);
    }
    JScrollPane registeredEventsScrollPane = new JScrollPane(registeredEventsPanel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    registeredEventsScrollPane.setMinimumSize(new Dimension(200, 160));
    c.fill = GridBagConstraints.HORIZONTAL;
    c.gridx = 0;
    c.gridy = 1;
    c.weightx = 1.0;
    c.weighty = 0.3;
    add(registeredEventsScrollPane, c);

    JPanel personalizedEventsPanel = new JPanel();
    personalizedEventsPanel.setBorder(BorderFactory.createTitledBorder("Upcoming Events"));
    List<Event> personalizedEvents = features.getPersonalizedEvents(user);
    for (Event event : personalizedEvents) {
      JButton eventButton = new JButton("<html>" + event.getEventName() + "<br/><br/>"
              + event.getEventStart() + "<br/><br/>" + event.getVenue().getName() + "</html>");
      eventButton.setBackground(Color.WHITE);
      eventButton.setFocusPainted(false);
      eventButton.setMinimumSize(new Dimension(200, 100));
      eventButton.setPreferredSize(new Dimension(200, 100));
      eventButton.setMaximumSize(new Dimension(200, 100));
      eventButton.addActionListener(e -> {
        PersonalizedEventDialog personalizedEventDialog = new PersonalizedEventDialog(frame,
                event, user, features);
        personalizedEventDialog.setVisible(true);});
      personalizedEventsPanel.add(eventButton);
    }
    JScrollPane personalizedEventsScrollPane = new JScrollPane(personalizedEventsPanel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    personalizedEventsScrollPane.setMinimumSize(new Dimension(200, 160));
    c.fill = GridBagConstraints.HORIZONTAL;
    c.gridx = 0;
    c.gridy = 2;
    c.weightx = 1.0;
    c.weighty = 0.3;
    add(personalizedEventsScrollPane, c);

    JPanel attendedEventsPanel = new JPanel();
    attendedEventsPanel.setBorder(BorderFactory.createTitledBorder("Attended Events"));
    List<Event> attendedEvents = features.getAttendedEvents(user);
    for (Event event : attendedEvents) {
      JButton eventButton = new JButton("<html>" + event.getEventName() + "<br/><br/>"
              + event.getEventStart() + "<br/><br/>" + event.getVenue().getName() + "</html>");
      eventButton.setBackground(Color.WHITE);
      eventButton.setFocusPainted(false);
      eventButton.setMinimumSize(new Dimension(200, 100));
      eventButton.setPreferredSize(new Dimension(200, 100));
      eventButton.setMaximumSize(new Dimension(200, 100));
      eventButton.addActionListener(e -> {
        AttendedEventDialog attendedEventDialog = new AttendedEventDialog(frame, event, user,
              features);
        attendedEventDialog.setVisible(true);});
      attendedEventsPanel.add(eventButton);
    }
    JScrollPane attendedEventsScrollPane = new JScrollPane(attendedEventsPanel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    attendedEventsScrollPane.setMinimumSize(new Dimension(200, 160));
    c.fill = GridBagConstraints.HORIZONTAL;
    c.gridx = 0;
    c.gridy = 3;
    c.weightx = 1.0;
    c.weighty = 0.3;
    add(attendedEventsScrollPane, c);
    c.gridx = 0;
    c.gridy = 4;
    c.weightx = 0.2;
    c.weighty = 0.0;
    JButton signOutButton = new JButton("Sign Out");
    signOutButton.setBackground(Color.WHITE);
    signOutButton.setFocusPainted(false);
    add(signOutButton, c);
    signOutButton.addActionListener(e -> {
      ((EventConnectViewImpl) frame).showPanel("Login");
    });

  }
}
