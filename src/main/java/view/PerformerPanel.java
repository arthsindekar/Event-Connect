package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import model.Event;
import controller.Features;
import model.Performer;

public class PerformerPanel extends JPanel {

  private final JPanel registeredPanel;
  private final JPanel upcomingPanel;
  private final JPanel eventDetailPanel;
  private EventConnectView eventConnectView;
  private Performer performer;

  public PerformerPanel(Performer performer, Features controller,EventConnectView eventConnectView)
  {
    this.performer = performer;
    setLayout(new BorderLayout());
    this.eventConnectView = eventConnectView;
    JPanel topPanel = new JPanel();
    // Title label
    JLabel title = new JLabel("Performer Dashboard", SwingConstants.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 18));
    topPanel.add(title);
    add(topPanel, BorderLayout.NORTH);

    JPanel mainSection = new JPanel(new GridLayout(1, 2));

    // 1 Registered Events
    registeredPanel = new JPanel();
    registeredPanel.setLayout(new BoxLayout(registeredPanel, BoxLayout.Y_AXIS));
    registeredPanel.setBorder(BorderFactory.createTitledBorder("Registered Events"));

    List<Event> registeredEvents = controller.getPerformerRegisteredEvents(performer.getUsername());
    for (Event event : registeredEvents) {
      JButton eventBtn = new JButton(event.getEventName());
      eventBtn.addActionListener(e -> showRegisteredEventOptions(event,performer,
              controller));
      registeredPanel.add(eventBtn);
    }

    // ️ Upcoming Events
    upcomingPanel = new JPanel();
    upcomingPanel.setLayout(new BoxLayout(upcomingPanel, BoxLayout.Y_AXIS));
    upcomingPanel.setBorder(BorderFactory.createTitledBorder("Upcoming Events"));

    List<Event> upcomingEvents = controller.getAllUpcomingEvents();
    for (Event event : upcomingEvents) {
      JButton eventBtn = new JButton(event.getEventName());
      eventBtn.addActionListener(e -> showUpcomingEventDetails(event,performer,
              controller));
      upcomingPanel.add(eventBtn);
    }

    mainSection.add(new JScrollPane(registeredPanel));
    mainSection.add(new JScrollPane(upcomingPanel));

    add(mainSection, BorderLayout.CENTER);

    //  Event detail panel
    eventDetailPanel = new JPanel();
    eventDetailPanel.setLayout(new BoxLayout(eventDetailPanel, BoxLayout.Y_AXIS));
    JButton signOutButton = new JButton("Sign Out");
    signOutButton.setBackground(Color.WHITE);
    signOutButton.setFocusPainted(false);
    topPanel.add(signOutButton);
    signOutButton.addActionListener(e -> {
      ((EventConnectViewImpl) eventConnectView).showPanel("Login");
    });
    add(eventDetailPanel, BorderLayout.SOUTH);
  }

  private void showRegisteredEventOptions(Event event, Performer performer, Features controller) {
    eventDetailPanel.removeAll();
    eventDetailPanel.setBorder(BorderFactory.createTitledBorder("Registered Event Options"));

    eventDetailPanel.add(new JLabel("You are registered for: " + event.getEventName()));

    JPanel buttonPanel = new JPanel(new FlowLayout());
    JButton cancelBtn = new JButton("Cancel Registration");
    JButton okBtn = new JButton("OK");

    cancelBtn.addActionListener(e -> {
      controller.cancelRegistration(event.getEventID(), performer.getUsername());
      JOptionPane.showMessageDialog(this, "Registration cancelled for " + event.getEventName());
      eventDetailPanel.removeAll();
      eventConnectView.refreshPerformer(controller);
    });

    okBtn.addActionListener(e -> {
      eventDetailPanel.removeAll();

    });

    buttonPanel.add(cancelBtn);
    buttonPanel.add(okBtn);
    eventDetailPanel.add(buttonPanel);

  }


  private void showUpcomingEventDetails(Event event, Performer performer, Features controller) {
    eventDetailPanel.removeAll();
    eventDetailPanel.setBorder(BorderFactory.createTitledBorder("Upcoming Event Details"));

    eventDetailPanel.add(new JLabel("Event Name: " + event.getEventName()));
    eventDetailPanel.add(new JLabel("Description: " + event.getEventDescription()));
    eventDetailPanel.add(new JLabel("Type: " + event.getEventType()));
    eventDetailPanel.add(new JLabel("Start: " + event.getEventStart()));
    eventDetailPanel.add(new JLabel("End: " + event.getEventEnd()));
    eventDetailPanel.add(new JLabel("Mode: " + event.getMode()));
    eventDetailPanel.add(new JLabel("Venue: " + event.getVenue().getName()));

    final JPanel buttonPanel = getConfirmationPanel(event, performer, controller);
    eventDetailPanel.add(buttonPanel);

  }

  private JPanel getConfirmationPanel(Event event, Performer performer, Features controller) {
    JPanel buttonPanel = new JPanel(new FlowLayout());
    JButton confirmBtn = new JButton("Register");
    JButton cancelBtn = new JButton("Cancel");

    confirmBtn.addActionListener(e -> {
      controller.confirmParticipation(event.getEventID(), performer.getUsername());
      JOptionPane.showMessageDialog(this, "Confirmed participation for " + event.getEventName());
      eventDetailPanel.removeAll();
      eventConnectView.refreshPerformer(controller);
    });

    cancelBtn.addActionListener(e -> {
      eventDetailPanel.removeAll();
      eventConnectView.refreshPerformer(controller);
    });

    buttonPanel.add(confirmBtn);
    buttonPanel.add(cancelBtn);
    return buttonPanel;
  }

  Performer getPerformer(){
    return performer;
  }

}
